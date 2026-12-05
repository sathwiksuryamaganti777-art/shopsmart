package com.shopsmart.dsa;

import com.shopsmart.model.*;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

/*
 * ============================================================
 *  DATA STRUCTURE: HashMap  (CO6)
 * ============================================================
 *
 *  WHAT IS A HASHMAP?
 *  -------------------
 *  A HashMap stores data as KEY --> VALUE pairs.
 *  You give it a KEY, and it returns the VALUE instantly.
 *
 *  Example:
 *    put("P001", Samsung Galaxy)   // store
 *    get("P001")                   // returns Samsung Galaxy
 *
 *  HOW IS IT SO FAST? (The Hashing Idea)
 *  ----------------------------------------
 *  Step 1: Take the key (e.g. "P001")
 *  Step 2: Run it through a HASH FUNCTION → produces an index
 *            hashCode("P001") % arraySize → say 7
 *  Step 3: Store the value at index 7 in an internal array
 *  Step 4: To retrieve, hash "P001" again → 7 → get value
 *
 *  Average time: O(1) — no need to search!
 *  Worst case:   O(n) — if many keys hash to same index (collision)
 *
 *  ============================================================
 *  WE USE TWO HashMaps HERE:
 *  ============================================================
 *
 *  1. ProductHashMap: ProductID (String) --> Product object
 *     - Fast product lookup by ID
 *     - Also supports search by name, filter by category
 *
 *  2. CustomerDataMap: CustomerID (String) --> Customer + Cart
 *     - Fast customer lookup
 *     - Each customer's cart (LinkedList) is linked here too
 * ============================================================
 */
public class ShopHashMaps {

    // MAP 1: ProductID --> Product
    private HashMap<String, Product> productMap;

    // MAP 2: CustomerID --> Customer
    private HashMap<String, Customer> customerMap;

    // MAP 3: CustomerID --> CartLinkedList (each customer's cart)
    private HashMap<String, CartLinkedList> cartMap;

    // MAP 4: CustomerID --> OrderHistoryList
    private HashMap<String, OrderHistoryList> historyMap;

    public ShopHashMaps() {
        productMap  = new HashMap<>();
        customerMap = new HashMap<>();
        cartMap     = new HashMap<>();
        historyMap  = new HashMap<>();
    }

    // ==========================================
    //  PRODUCT MAP operations
    // ==========================================

    // Store a product  O(1)
    public void addProduct(Product p) {
        productMap.put(p.getProductId(), p);
    }

    // Retrieve product by ID  O(1)
    public Product getProduct(String productId) {
        return productMap.get(productId);
    }

    // Check if product exists  O(1)
    public boolean productExists(String productId) {
        return productMap.containsKey(productId);
    }

    // Search by name keyword  O(n) — must scan all
    public List<Product> searchByName(String keyword) {
        List<Product> results = new ArrayList<>();
        for (Product p : productMap.values()) {
            if (p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(p);
            }
        }
        return results;
    }

    // Filter by category  O(n)
    public List<Product> filterByCategory(String category) {
        List<Product> results = new ArrayList<>();
        for (Product p : productMap.values()) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                results.add(p);
            }
        }
        return results;
    }

    // Sort all products by price (uses Collections sort = O(n log n))
    public List<Product> sortByPrice(boolean ascending) {
        List<Product> list = new ArrayList<>(productMap.values());
        list.sort((a, b) -> ascending
                ? Double.compare(a.getPrice(), b.getPrice())
                : Double.compare(b.getPrice(), a.getPrice()));
        return list;
    }

    // Sort all products by rating (highest first)
    public List<Product> sortByRating() {
        List<Product> list = new ArrayList<>(productMap.values());
        list.sort((a, b) -> Double.compare(b.getRating(), a.getRating()));
        return list;
    }

    public void displayAllProducts() {
        System.out.println("    All Products (" + productMap.size() + " total):");
        System.out.println("    " + "-".repeat(75));
        int i = 1;
        for (Product p : productMap.values()) {
            System.out.println("    " + i++ + ". " + p);
        }
    }

    public java.util.Collection<Product> getAllProducts() {
        return productMap.values();
    }

    // ==========================================
    //  CUSTOMER MAP operations
    // ==========================================

    // Register a new customer  O(1)
    public void addCustomer(Customer c) {
        customerMap.put(c.getCustomerId(), c);
        cartMap.put(c.getCustomerId(), new CartLinkedList());   // create empty cart
        historyMap.put(c.getCustomerId(), new OrderHistoryList()); // empty history
        System.out.println("    Registered: " + c.getName()
                + " [" + c.getCustomerId() + "]");
    }

    // Retrieve customer by ID  O(1)
    public Customer getCustomer(String customerId) {
        return customerMap.get(customerId);
    }

    public boolean customerExists(String customerId) {
        return customerMap.containsKey(customerId);
    }

    // Get the cart (linked list) for a customer  O(1)
    public CartLinkedList getCart(String customerId) {
        return cartMap.get(customerId);
    }

    // Get order history for a customer  O(1)
    public OrderHistoryList getHistory(String customerId) {
        return historyMap.get(customerId);
    }

    public void displayAllCustomers() {
        System.out.println("    Registered Customers (" + customerMap.size() + "):");
        System.out.println("    " + "-".repeat(65));
        int i = 1;
        for (Customer c : customerMap.values()) {
            System.out.println("    " + i++ + ". " + c);
        }
    }
}
