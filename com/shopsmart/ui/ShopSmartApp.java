package com.shopsmart.ui;

import com.shopsmart.model.*;
import com.shopsmart.dsa.SortingDemo;
import com.shopsmart.service.*;
import java.util.*;

/*
 * ============================================================
 *  MAIN CLASS: ShopSmartApp
 * ============================================================
 *  This is the entry point of the application.
 *  It shows a console menu and calls the right service methods.
 *
 *  HOW TO RUN IN STS IDE:
 *   Right-click ShopSmartApp.java --> Run As --> Java Application
 * ============================================================
 */
public class ShopSmartApp {

    // The main system that holds all DSA structures
    private static ShopSmartSystem sys = new ShopSmartSystem();

    // Scanner reads user input from the console
    private static Scanner input = new Scanner(System.in);

    /*
     * main() is always the starting point of a Java program.
     */
    public static void main(String[] args) {
        printBanner();
        DataSeeder.seed(sys);   // load sample data
        mainMenu();
    }

    // =============================================
    //  MAIN MENU
    // =============================================
    private static void mainMenu() {
        while (true) {
            System.out.println("\n  " + "=".repeat(58));
            System.out.println("             SHOPSMART - MAIN MENU");
            System.out.println("  " + "=".repeat(58));
            System.out.println("  [1]  Product Catalog          (HashMap + Search)");
            System.out.println("  [2]  Customer Management      (HashMap)");
            System.out.println("  [3]  Shopping Cart            (Linked List)");
            System.out.println("  [4]  Undo Cart / History      (Stack)");
            System.out.println("  [5]  Place & Process Orders   (Queue)");
            System.out.println("  [6]  Order Rollback           (Stack)");
            System.out.println("  [7]  Delivery Slots           (Circular Queue)");
            System.out.println("  [8]  Express Dispatch         (Priority Queue / Heap)");
            System.out.println("  [9]  Warehouse Bins           (Array + Search)");
            System.out.println("  [10] Sorting Algorithm Demo   (Bubble, Selection, TimSort)");
            System.out.println("  [11] Top-5 Best Sellers       (Min-Heap)");
            System.out.println("  [12] Support Tickets          (Return / Refund)");
            System.out.println("  [0]  Exit");
            System.out.println("  " + "-".repeat(58));
            System.out.print("  Enter your choice: ");

            int choice = readInt();
            switch (choice) {
                case 1:  productMenu();    break;
                case 2:  customerMenu();   break;
                case 3:  cartMenu();       break;
                case 4:  undoMenu();       break;
                case 5:  orderMenu();      break;
                case 6:  rollbackMenu();   break;
                case 7:  deliveryMenu();   break;
                case 8:  priorityMenu();   break;
                case 9:  warehouseMenu();  break;
                case 10: sortingDemo();    break;
                case 11:
                    System.out.println();
                    sys.showTopK();
                    pause();
                    break;
                case 12: ticketMenu();     break;
                case 0:
                    System.out.println("\n  Goodbye! Thank you for using ShopSmart.\n");
                    System.exit(0);
                default:
                    System.out.println("  Invalid choice. Please enter 0-12.");
            }
        }
    }

    // =============================================
    //  [1] PRODUCT CATALOG MENU
    // =============================================
    private static void productMenu() {
        while (true) {
            sectionHeader("PRODUCT CATALOG", "CO6: HashMap | CO2: Search & Sort");
            System.out.println("  [1] View all products");
            System.out.println("  [2] Find product by ID      --> O(1) HashMap lookup");
            System.out.println("  [3] Search by name keyword  --> O(n) linear scan");
            System.out.println("  [4] Filter by category");
            System.out.println("  [5] Sort by price (low to high)");
            System.out.println("  [6] Sort by price (high to low)");
            System.out.println("  [7] Sort by rating");
            System.out.println("  [8] Add new product");
            System.out.println("  [0] Back");
            System.out.print("  Choice: ");
            int c = readInt();

            switch (c) {
                case 1:
                    System.out.println();
                    sys.showAllProducts();
                    break;
                case 2:
                    System.out.print("  Enter Product ID (e.g. P001): ");
                    String pid = input.next().trim().toUpperCase();
                    Product p = sys.findProductById(pid);
                    System.out.println(p != null
                            ? "\n  Found: " + p
                            : "\n  Product not found.");
                    break;
                case 3:
                    System.out.print("  Enter search keyword: ");
                    String kw = input.next().trim();
                    List<Product> found = sys.searchProducts(kw);
                    if (found.isEmpty()) System.out.println("  No products matched.");
                    else { System.out.println("  Matches (" + found.size() + "):"); found.forEach(r -> System.out.println("    " + r)); }
                    break;
                case 4:
                    System.out.print("  Category (Electronics/Clothing/Footwear/Appliances/Books/Health/Beauty): ");
                    String cat = input.next().trim();
                    List<Product> catList = sys.getAllProducts().stream()
                            .filter(pr -> pr.getCategory().equalsIgnoreCase(cat))
                            .collect(java.util.stream.Collectors.toList());
                    if (catList.isEmpty()) System.out.println("  No products in that category.");
                    else catList.forEach(pr -> System.out.println("    " + pr));
                    break;
                case 5:
                    System.out.println();
                    sys.sortByPrice(true).forEach(pr ->
                        System.out.printf("    %-30s Rs.%.0f%n", pr.getName(), pr.getPrice()));
                    break;
                case 6:
                    System.out.println();
                    sys.sortByPrice(false).forEach(pr ->
                        System.out.printf("    %-30s Rs.%.0f%n", pr.getName(), pr.getPrice()));
                    break;
                case 7:
                    System.out.println();
                    sys.sortByRating().forEach(pr ->
                        System.out.printf("    %-30s Rating: %.1f%n", pr.getName(), pr.getRating()));
                    break;
                case 8:
                    System.out.print("  Product ID: "); String npid = input.next().toUpperCase();
                    System.out.print("  Name: ");       input.nextLine(); String nname = input.nextLine().trim();
                    System.out.print("  Category: ");   String ncat = input.next();
                    System.out.print("  Price: ");      double nprice  = input.nextDouble();
                    System.out.print("  Rating: ");     double nrating = input.nextDouble();
                    System.out.print("  Stock: ");      int    nstock  = input.nextInt();
                    sys.addProduct(new Product(npid, nname, ncat, nprice, nrating, nstock));
                    System.out.println("  [OK] Product added.");
                    break;
                case 0: return;
                default: System.out.println("  Invalid choice.");
            }
            pause();
        }
    }

    // =============================================
    //  [2] CUSTOMER MENU
    // =============================================
    private static void customerMenu() {
        while (true) {
            sectionHeader("CUSTOMER MANAGEMENT", "CO6: HashMap");
            System.out.println("  [1] View all customers");
            System.out.println("  [2] View order history for a customer  (Linked List)");
            System.out.println("  [3] Register new customer");
            System.out.println("  [0] Back");
            System.out.print("  Choice: ");
            int c = readInt();
            switch (c) {
                case 1: System.out.println(); sys.showAllCustomers();          break;
                case 2:
                    System.out.print("  Customer ID (C001 to C005): ");
                    sys.showOrderHistory(input.next().trim().toUpperCase());
                    break;
                case 3:
                    System.out.print("  Customer ID: ");   String cid   = input.next().toUpperCase();
                    System.out.print("  Full Name: ");     input.nextLine(); String cname = input.nextLine().trim();
                    System.out.print("  Email: ");         String cemail = input.next();
                    System.out.print("  Address: ");       input.nextLine(); String caddr = input.nextLine().trim();
                    System.out.print("  Membership (REGULAR/PREMIUM/VIP): "); String cmem = input.next().toUpperCase();
                    sys.registerCustomer(new Customer(cid, cname, cemail, caddr, cmem));
                    break;
                case 0: return;
            }
            pause();
        }
    }

    // =============================================
    //  [3] CART MENU
    // =============================================
    private static void cartMenu() {
        while (true) {
            sectionHeader("SHOPPING CART", "CO3: Singly Linked List");
            System.out.println("  CONCEPT: Cart items are stored as a Linked List.");
            System.out.println("  Each node holds one product. Nodes are linked by pointers.\n");
            System.out.println("  [1] Add item to cart     --> Linked List: append at end O(n)");
            System.out.println("  [2] Remove item from cart--> Linked List: find & unlink O(n)");
            System.out.println("  [3] View cart            --> Linked List: traverse O(n)");
            System.out.println("  [0] Back");
            System.out.print("  Choice: ");
            int c = readInt();
            if (c == 0) return;
            if (c < 1 || c > 3) { System.out.println("  Invalid choice."); pause(); continue; }

            System.out.print("  Customer ID (e.g. C001): ");
            String cid = input.next().trim().toUpperCase();

            switch (c) {
                case 1:
                    System.out.print("  Product ID (e.g. P001): ");
                    String pid = input.next().trim().toUpperCase();
                    System.out.print("  Quantity: ");
                    int qty = readInt();
                    sys.addToCart(cid, pid, qty);
                    break;
                case 2:
                    System.out.print("  Product ID to remove: ");
                    sys.removeFromCart(cid, input.next().trim().toUpperCase());
                    break;
                case 3:
                    System.out.println();
                    sys.showCart(cid);
                    break;
            }
            pause();
        }
    }

    // =============================================
    //  [4] UNDO MENU
    // =============================================
    private static void undoMenu() {
        while (true) {
            sectionHeader("UNDO CART / HISTORY", "CO4: Stack (LIFO)");
            System.out.println("  CONCEPT: Every add/remove in cart is recorded in a Stack.");
            System.out.println("  Undo = POP the last action and REVERSE it.\n");
            System.out.println("  [1] Undo last cart action  --> Stack: pop O(1)");
            System.out.println("  [2] View cart action history --> Stack: display");
            System.out.println("  [0] Back");
            System.out.print("  Choice: ");
            int c = readInt();
            if (c == 0) return;

            System.out.print("  Customer ID: ");
            String cid = input.next().trim().toUpperCase();

            if (c == 1) sys.undoLastCartAction(cid);
            else if (c == 2) sys.showCartHistory(cid);
            pause();
        }
    }

    // =============================================
    //  [5] ORDER MENU
    // =============================================
    private static void orderMenu() {
        while (true) {
            sectionHeader("ORDER MANAGEMENT", "CO4: FIFO Queue");
            System.out.println("  CONCEPT: Orders wait in a FIFO Queue.");
            System.out.println("  The FIRST order placed is the FIRST to be fulfilled.\n");
            System.out.println("  [1] Place new order      --> Queue: enqueue O(1)");
            System.out.println("  [2] Process next order   --> Queue: dequeue O(1)");
            System.out.println("  [3] View fulfillment queue");
            System.out.println("  [0] Back");
            System.out.print("  Choice: ");
            int c = readInt();
            switch (c) {
                case 1:
                    System.out.print("  Customer ID: ");
                    String cid = input.next().trim().toUpperCase();
                    System.out.println("  Priority: [1] STANDARD  [2] EXPRESS  [3] SAME_DAY");
                    System.out.print("  Choice: ");
                    int pChoice = readInt();
                    Order.Priority priority = Order.Priority.STANDARD;
                    if (pChoice == 2) priority = Order.Priority.EXPRESS;
                    if (pChoice == 3) priority = Order.Priority.SAME_DAY;
                    sys.placeOrder(cid, priority);
                    break;
                case 2:
                    sys.processNextOrder();
                    break;
                case 3:
                    System.out.println();
                    sys.showFulfillmentQueue();
                    break;
                case 0: return;
            }
            pause();
        }
    }

    // =============================================
    //  [6] ROLLBACK MENU
    // =============================================
    private static void rollbackMenu() {
        while (true) {
            sectionHeader("ORDER ROLLBACK", "CO4: Stack (LIFO)");
            System.out.println("  CONCEPT: Order processing steps are pushed onto a Stack.");
            System.out.println("  On failure, we POP each step and reverse it (rollback).\n");
            System.out.println("  [1] View processing progress for an order");
            System.out.println("  [2] Rollback an order");
            System.out.println("  [0] Back");
            System.out.print("  Choice: ");
            int c = readInt();
            if (c == 0) return;
            System.out.print("  Order ID (e.g. ORD-1001): ");
            String oid = input.next().trim().toUpperCase();
            if (c == 1)      sys.showProcessingProgress(oid);
            else if (c == 2) sys.rollbackOrder(oid);
            pause();
        }
    }

    // =============================================
    //  [7] DELIVERY SLOTS MENU
    // =============================================
    private static void deliveryMenu() {
        while (true) {
            sectionHeader("DELIVERY SLOTS", "CO4: Circular Queue");
            System.out.println("  CONCEPT: 6 time slots in a day rotate in a Circular Queue.");
            System.out.println("  When a slot is used and freed, rear WRAPS AROUND to reuse it.\n");
            System.out.println("  [1] View all delivery slots");
            System.out.println("  [2] Release front slot (delivery completed)");
            System.out.println("  [0] Back");
            System.out.print("  Choice: ");
            int c = readInt();
            switch (c) {
                case 1: System.out.println(); sys.showDeliverySlots();  break;
                case 2: sys.releaseDeliverySlot();                       break;
                case 0: return;
            }
            pause();
        }
    }

    // =============================================
    //  [8] PRIORITY / HEAP MENU
    // =============================================
    private static void priorityMenu() {
        while (true) {
            sectionHeader("EXPRESS DISPATCH", "CO5: Max-Heap (Priority Queue)");
            System.out.println("  CONCEPT: Orders are arranged in a Max-Heap by priority.");
            System.out.println("  SAME_DAY orders are ALWAYS dispatched before EXPRESS or STANDARD.\n");
            System.out.println("  [1] View priority queue");
            System.out.println("  [2] Dispatch highest priority order  --> extractMax O(log n)");
            System.out.println("  [0] Back");
            System.out.print("  Choice: ");
            int c = readInt();
            switch (c) {
                case 1: System.out.println(); sys.showPriorityQueue();      break;
                case 2:
                    Order dispatched = sys.dispatchHighestPriority();
                    if (dispatched != null)
                        System.out.println("  Dispatched: " + dispatched);
                    break;
                case 0: return;
            }
            pause();
        }
    }

    // =============================================
    //  [9] WAREHOUSE MENU
    // =============================================
    private static void warehouseMenu() {
        while (true) {
            sectionHeader("WAREHOUSE BINS", "CO3: Array | CO2: Linear & Binary Search");
            System.out.println("  CONCEPT: 20 physical bins stored in an array.");
            System.out.println("  Linear Search = check one by one O(n)");
            System.out.println("  Binary Search = divide & conquer on sorted array O(log n)\n");
            System.out.println("  [1] View all bins");
            System.out.println("  [2] Linear Search - find bin for a product  O(n)");
            System.out.println("  [3] Binary Search - find bin by bin name    O(log n)");
            System.out.println("  [0] Back");
            System.out.print("  Choice: ");
            int c = readInt();
            switch (c) {
                case 1: System.out.println(); sys.showWarehouse(); break;
                case 2:
                    System.out.print("  Product ID to locate (e.g. P005): ");
                    sys.warehouseLinearSearch(input.next().trim().toUpperCase());
                    break;
                case 3:
                    System.out.print("  Bin name to find (e.g. BIN-07): ");
                    sys.warehouseBinarySearch(input.next().trim().toUpperCase());
                    break;
                case 0: return;
            }
            pause();
        }
    }

    // =============================================
    //  [10] SORTING DEMO
    // =============================================
    private static void sortingDemo() {
        sectionHeader("SORTING ALGORITHM DEMO", "CO1: Complexity Analysis | CO2: Algorithms");

        List<Product> all = new ArrayList<>(sys.getAllProducts());

        System.out.println("\n  Comparing Bubble Sort vs Selection Sort vs TimSort");
        System.out.println("  All sorting by PRICE (low to high):");
        System.out.println("  " + "-".repeat(55));

        Product[] bubble    = SortingDemo.bubbleSortByPrice(all);
        Product[] selection = SortingDemo.selectionSortByPrice(all);
        Product[] timsorted = SortingDemo.timSortByPrice(all);

        SortingDemo.printSorted(bubble, "Bubble Sort by Price");

        System.out.println("\n  Now sorting by RATING (high to low) using TimSort:");
        Product[] byRating = SortingDemo.sortByRating(all);
        SortingDemo.printSorted(byRating, "Rating Sort");

        System.out.println("\n  " + "=".repeat(55));
        System.out.println("  COMPLEXITY COMPARISON SUMMARY:");
        System.out.println("  " + "-".repeat(55));
        System.out.println("  Algorithm      | Best    | Average  | Worst   | Space");
        System.out.println("  " + "-".repeat(55));
        System.out.println("  Bubble Sort    | O(n)    | O(n^2)   | O(n^2)  | O(1)");
        System.out.println("  Selection Sort | O(n^2)  | O(n^2)   | O(n^2)  | O(1)");
        System.out.println("  TimSort        | O(n)    | O(nlogn) | O(nlogn)| O(n)");
        System.out.println("  Binary Search  | O(1)    | O(log n) | O(log n)| O(1)");
        System.out.println("  HashMap get    | O(1)    | O(1)     | O(n)    | O(n)");
        System.out.println("  " + "=".repeat(55));
        System.out.println("\n  KEY TAKEAWAY:");
        System.out.println("  For 12 products all algorithms are fast.");
        System.out.println("  For 1 MILLION products: TimSort takes ~20M ops");
        System.out.println("  while Bubble Sort takes ~1 TRILLION ops!");

        pause();
    }

    // =============================================
    //  [12] SUPPORT TICKET MENU
    // =============================================
    private static void ticketMenu() {
        while (true) {
            sectionHeader("SUPPORT TICKETS", "Returns / Refunds / Complaints");
            System.out.println("  [1] Raise a new ticket");
            System.out.println("  [2] View all tickets");
            System.out.println("  [0] Back");
            System.out.print("  Choice: ");
            int c = readInt();
            switch (c) {
                case 1:
                    System.out.print("  Customer ID: ");  String cid = input.next().toUpperCase();
                    System.out.print("  Order ID: ");     String oid = input.next().toUpperCase();
                    System.out.print("  Type (RETURN/REFUND/COMPLAINT/QUERY): "); String type = input.next().toUpperCase();
                    System.out.print("  Description: ");  input.nextLine(); String desc = input.nextLine().trim();
                    sys.raiseTicket(cid, oid, type, desc);
                    break;
                case 2:
                    System.out.println();
                    sys.showAllTickets();
                    break;
                case 0: return;
            }
            pause();
        }
    }

    // =============================================
    //  HELPER METHODS
    // =============================================

    private static void printBanner() {
        System.out.println("\n");
        System.out.println("  " + "=".repeat(58));
        System.out.println("        SHOPSMART E-COMMERCE SYSTEM");
        System.out.println("        DSA Project - Java Console Application");
        System.out.println("        Data Structures: LL | Stack | Queue | Heap | HashMap");
        System.out.println("  " + "=".repeat(58));
    }

    private static void sectionHeader(String title, String concept) {
        System.out.println("\n  " + "=".repeat(58));
        System.out.println("   " + title);
        System.out.println("   DSA: " + concept);
        System.out.println("  " + "-".repeat(58));
    }

    // Read an integer safely — won't crash on bad input
    private static int readInt() {
        try {
            return input.nextInt();
        } catch (InputMismatchException e) {
            input.nextLine(); // clear bad input
            return -1;
        }
    }

    // Wait for Enter before showing next menu
    private static void pause() {
        System.out.print("\n  Press Enter to continue...");
        try {
            input.nextLine();
            input.nextLine();
        } catch (Exception ignored) {}
    }
}
