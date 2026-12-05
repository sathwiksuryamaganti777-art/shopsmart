package com.shopsmart.service;

import com.shopsmart.model.*;
import com.shopsmart.dsa.*;
import java.util.*;

/*
 * ============================================================
 *  SERVICE: ShopSmartSystem
 * ============================================================
 *  This is the BRAIN of the application.
 *  It holds all DSA components and connects them together.
 *
 *  Think of it as the "back office" that coordinates:
 *   - Product catalog (HashMap)
 *   - Customer carts  (HashMap + Linked List)
 *   - Order queue     (FIFO Queue)
 *   - Delivery slots  (Circular Queue)
 *   - Priority orders (Max-Heap)
 *   - Undo actions    (Stack)
 *   - Warehouse       (Array)
 *   - Top products    (Min-Heap)
 * ============================================================
 */
public class ShopSmartSystem {

    // ---- All DSA components ----
    private ShopHashMaps     shopMaps;         // CO6: HashMaps
    private WarehouseBinArray warehouse;       // CO3: Array
    private OrderFulfillmentQueue orderQueue;  // CO4: FIFO Queue
    private DeliveryCircularQueue deliveryQ;   // CO4: Circular Queue
    private ExpressOrderHeap      priorityHeap;// CO5: Max-Heap
    private TopKProductsHeap      topK;        // CO5: Min-Heap
    private HashMap<String, CartUndoStack>      undoStacks; // CO4: Stack per customer
    private HashMap<String, OrderRollbackStack> procStacks; // CO4: Rollback per order

    // Counters for generating IDs
    private int orderIdCounter  = 1000;
    private int ticketIdCounter = 5000;

    // Support tickets stored in a simple HashMap
    private HashMap<String, String> tickets;   // ticketId --> description

    public ShopSmartSystem() {
        shopMaps     = new ShopHashMaps();
        warehouse    = new WarehouseBinArray();
        orderQueue   = new OrderFulfillmentQueue();
        deliveryQ    = new DeliveryCircularQueue(6);
        priorityHeap = new ExpressOrderHeap();
        topK         = new TopKProductsHeap(5);
        undoStacks   = new HashMap<>();
        procStacks   = new HashMap<>();
        tickets      = new HashMap<>();
    }

    // =============================================
    //  PRODUCT OPERATIONS
    // =============================================

    public void addProduct(Product p) {
        shopMaps.addProduct(p);
        warehouse.assignBin(p.getProductId(), p.getStock());
        topK.offer(p);
    }

    public Product findProductById(String id) {
        return shopMaps.getProduct(id);
    }

    public List<Product> searchProducts(String keyword) {
        return shopMaps.searchByName(keyword);
    }

    public void showAllProducts() {
        shopMaps.displayAllProducts();
    }

    public List<Product> sortByPrice(boolean asc) {
        return shopMaps.sortByPrice(asc);
    }

    public List<Product> sortByRating() {
        return shopMaps.sortByRating();
    }

    // =============================================
    //  CUSTOMER OPERATIONS
    // =============================================

    public void registerCustomer(Customer c) {
        shopMaps.addCustomer(c);
        undoStacks.put(c.getCustomerId(), new CartUndoStack());
    }

    public Customer findCustomer(String id) {
        return shopMaps.getCustomer(id);
    }

    public boolean customerExists(String id) {
        return shopMaps.customerExists(id);
    }

    public void showAllCustomers() {
        shopMaps.displayAllCustomers();
    }

    // =============================================
    //  CART OPERATIONS  (CO3 Linked List + CO4 Stack)
    // =============================================

    public void addToCart(String customerId, String productId, int qty) {
        // Validate customer
        if (!shopMaps.customerExists(customerId)) {
            System.out.println("    ERROR: Customer not found: " + customerId);
            return;
        }
        // Validate product
        Product p = shopMaps.getProduct(productId);
        if (p == null) {
            System.out.println("    ERROR: Product not found: " + productId);
            return;
        }
        // Check stock
        if (p.getStock() < qty) {
            System.out.println("    ERROR: Not enough stock. Available: " + p.getStock());
            return;
        }
        // Add to linked list cart
        CartItem item = new CartItem(productId, p.getName(), qty, p.getPrice());
        shopMaps.getCart(customerId).addItem(item);

        // Record action in undo stack
        undoStacks.get(customerId).push(
            new CartUndoStack.Action(CartUndoStack.ActionType.ADD, item)
        );
    }

    public void removeFromCart(String customerId, String productId) {
        if (!shopMaps.customerExists(customerId)) return;
        Product p = shopMaps.getProduct(productId);
        CartLinkedList cart = shopMaps.getCart(customerId);
        boolean removed = cart.removeItem(productId);

        if (removed && p != null) {
            CartItem item = new CartItem(productId, p.getName(), 0, p.getPrice());
            undoStacks.get(customerId).push(
                new CartUndoStack.Action(CartUndoStack.ActionType.REMOVE, item)
            );
        }
    }

    // UNDO: reverse the last cart action using the Stack
    public void undoLastCartAction(String customerId) {
        CartUndoStack stack = undoStacks.get(customerId);
        if (stack == null || stack.isEmpty()) {
            System.out.println("    Nothing to undo.");
            return;
        }
        CartUndoStack.Action lastAction = stack.pop();
        System.out.println("    [Undo] Reversing: " + lastAction);

        CartLinkedList cart = shopMaps.getCart(customerId);
        if (lastAction.type == CartUndoStack.ActionType.ADD) {
            // We added something — undo means remove it
            cart.removeItem(lastAction.item.getProductId());
        } else {
            // We removed something — undo means add it back
            cart.addItem(lastAction.item);
        }
    }

    public void showCart(String customerId) {
        CartLinkedList cart = shopMaps.getCart(customerId);
        if (cart == null) { System.out.println("    Cart not found."); return; }
        cart.display();
    }

    public void showCartHistory(String customerId) {
        CartUndoStack stack = undoStacks.get(customerId);
        if (stack != null) stack.displayHistory();
    }

    // =============================================
    //  ORDER OPERATIONS  (CO4 Queue + CO5 Heap)
    // =============================================

    public Order placeOrder(String customerId, Order.Priority priority) {
        if (!shopMaps.customerExists(customerId)) {
            System.out.println("    ERROR: Customer not found.");
            return null;
        }
        CartLinkedList cart = shopMaps.getCart(customerId);
        if (cart.isEmpty()) {
            System.out.println("    ERROR: Cart is empty. Add products first!");
            return null;
        }

        String orderId = "ORD-" + (++orderIdCounter);
        Customer customer = shopMaps.getCustomer(customerId);
        Order order = new Order(orderId, customerId, customer.getAddress(), priority);

        // Transfer cart items to order
        for (CartItem item : cart.getAllItems()) {
            order.addItem(item);
            // Update stock and sales count
            Product p = shopMaps.getProduct(item.getProductId());
            if (p != null) {
                p.decrementStock(item.getQuantity());
                p.incrementSales(item.getQuantity());
                topK.offer(p);  // update top-K heap
            }
        }

        // CO4: Add to FIFO fulfillment queue
        orderQueue.enqueue(order);

        // CO5: Add to max-heap for priority dispatch
        priorityHeap.insert(order);

        // CO4: Book a delivery slot in circular queue
        deliveryQ.assignSlot(orderId);

        // CO3: Add to customer's order history linked list
        shopMaps.getHistory(customerId).addOrder(order);

        // CO4: Start processing stack for rollback capability
        OrderRollbackStack rStack = new OrderRollbackStack(orderId);
        procStacks.put(orderId, rStack);

        // Clear cart after successful order
        cart.clear();
        System.out.println("\n    [OK] Order Placed Successfully!");
        System.out.println("    " + order);
        return order;
    }

    // Process the NEXT order from FIFO queue
    public Order processNextOrder() {
        Order order = orderQueue.dequeue();
        if (order == null) return null;

        // Push processing steps onto rollback stack
        OrderRollbackStack rStack = procStacks.get(order.getOrderId());
        if (rStack != null) {
            rStack.pushStep(OrderRollbackStack.Step.PAYMENT_VERIFIED);
            rStack.pushStep(OrderRollbackStack.Step.INVENTORY_RESERVED);
            rStack.pushStep(OrderRollbackStack.Step.ORDER_CONFIRMED);
            rStack.pushStep(OrderRollbackStack.Step.INVOICE_GENERATED);
            rStack.pushStep(OrderRollbackStack.Step.DISPATCHED);
        }
        order.setStatus(Order.Status.SHIPPED);
        System.out.println("    [OK] Order processed and shipped: " + order.getOrderId());
        return order;
    }

    // Extract HIGHEST priority order from heap
    public Order dispatchHighestPriority() {
        return priorityHeap.extractMax();
    }

    // Rollback an order's processing steps
    public void rollbackOrder(String orderId) {
        OrderRollbackStack rStack = procStacks.get(orderId);
        if (rStack != null) rStack.rollback();
        else System.out.println("    No processing record found for: " + orderId);
    }

    public void showProcessingProgress(String orderId) {
        OrderRollbackStack rStack = procStacks.get(orderId);
        if (rStack != null) rStack.showProgress();
        else System.out.println("    No record found for order: " + orderId);
    }

    public void showOrderHistory(String customerId) {
        Customer c = shopMaps.getCustomer(customerId);
        if (c == null) { System.out.println("    Customer not found."); return; }
        System.out.println("    Order History for " + c.getName() + ":");
        shopMaps.getHistory(customerId).display();
    }

    // =============================================
    //  SUPPORT TICKETS
    // =============================================

    public void raiseTicket(String customerId, String orderId,
                             String type, String desc) {
        String tid = "TKT-" + (++ticketIdCounter);
        String entry = tid + " | " + type + " | Customer: " + customerId
                + " | Order: " + orderId + " | " + desc + " | [OPEN]";
        tickets.put(tid, entry);
        System.out.println("    [OK] Ticket raised: " + entry);
    }

    public void showAllTickets() {
        if (tickets.isEmpty()) {
            System.out.println("    No tickets raised yet.");
            return;
        }
        System.out.println("    All Support Tickets (" + tickets.size() + "):");
        int i = 1;
        for (String t : tickets.values()) {
            System.out.println("    " + i++ + ". " + t);
        }
    }

    // =============================================
    //  DISPLAY HELPERS
    // =============================================

    public void showFulfillmentQueue()   { orderQueue.display(); }
    public void showDeliverySlots()      { deliveryQ.display(); }
    public void showPriorityQueue()      { priorityHeap.display(); }
    public void showTopK()               { topK.display(); }
    public void showWarehouse()          { warehouse.display(); }
    public void releaseDeliverySlot()    { deliveryQ.releaseSlot(); }

    public void warehouseLinearSearch(String productId) {
        warehouse.linearSearch(productId);
    }

    public void warehouseBinarySearch(String binId) {
        warehouse.binarySearch(binId);
    }

    // Expose maps for sorting demo
    public java.util.Collection<Product> getAllProducts() {
        return shopMaps.getAllProducts();
    }
}
