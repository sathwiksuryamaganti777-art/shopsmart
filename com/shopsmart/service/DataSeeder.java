package com.shopsmart.service;

import com.shopsmart.model.*;

/*
 * DataSeeder: Adds sample products and customers when app starts.
 * This gives us realistic data to demonstrate all DSA operations.
 */
public class DataSeeder {

    public static void seed(ShopSmartSystem sys) {
        System.out.println("\n  Loading sample data...\n");

        // ---- Add 12 Products ----
        System.out.println("  Adding products to catalog (HashMap + Warehouse Array):");
        Product[] products = {
            new Product("P001", "Samsung Galaxy S24",         "Electronics", 74999, 4.5,  50),
            new Product("P002", "Apple iPhone 15",            "Electronics", 79999, 4.7,  30),
            new Product("P003", "Sony WH-1000XM5 Headphones", "Electronics", 29999, 4.8,  80),
            new Product("P004", "Nike Air Max 270",           "Footwear",     8999, 4.3, 120),
            new Product("P005", "Levis 511 Slim Jeans",       "Clothing",     3499, 4.2, 200),
            new Product("P006", "Prestige Induction Cooktop", "Appliances",   2999, 4.4,  60),
            new Product("P007", "Atomic Habits by J. Clear",  "Books",         399, 4.9, 500),
            new Product("P008", "Whey Protein Isolate 1kg",   "Health",       2499, 4.6,  90),
            new Product("P009", "Boat Rockerz 255 Pro",       "Electronics",  1499, 4.1, 150),
            new Product("P010", "Himalaya Face Wash 150ml",   "Beauty",        149, 4.3, 300),
            new Product("P011", "Dell Inspiron 15 Laptop",    "Electronics", 54999, 4.4,  25),
            new Product("P012", "Godrej Refrigerator 260L",   "Appliances",  24999, 4.5,  15),
        };
        for (Product p : products) sys.addProduct(p);

        // Simulate prior sales for Top-K demo
        products[1].incrementSales(520);   // iPhone
        products[0].incrementSales(340);   // Samsung
        products[6].incrementSales(980);   // Atomic Habits
        products[2].incrementSales(210);   // Headphones
        products[8].incrementSales(430);   // Boat Rockerz

        // ---- Add 5 Customers ----
        System.out.println("\n  Registering customers (HashMap):");
        Customer[] customers = {
            new Customer("C001", "Arjun Sharma",  "arjun@gmail.com",  "Banjara Hills, Hyderabad", "PREMIUM"),
            new Customer("C002", "Priya Reddy",   "priya@gmail.com",  "Jubilee Hills, Hyderabad", "VIP"),
            new Customer("C003", "Rahul Mehta",   "rahul@gmail.com",  "Kondapur, Hyderabad",      "REGULAR"),
            new Customer("C004", "Sneha Patel",   "sneha@gmail.com",  "Madhapur, Hyderabad",      "PREMIUM"),
            new Customer("C005", "Kiran Kumar",   "kiran@gmail.com",  "Gachibowli, Hyderabad",    "REGULAR"),
        };
        for (Customer c : customers) sys.registerCustomer(c);

        System.out.println("\n  [OK] Sample data loaded: "
                + products.length + " products, "
                + customers.length + " customers.\n");
        System.out.println("  " + "=".repeat(60));
    }
}
