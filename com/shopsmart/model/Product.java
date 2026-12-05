package com.shopsmart.model;

/*
 * ============================================================
 *  CLASS: Product
 * ============================================================
 *  This class represents ONE product in our online shop.
 *  Think of it like a single row in a product catalog.
 *
 *  It stores:
 *   - productId  : unique code like "P001"
 *   - name       : product name
 *   - category   : Electronics, Clothing, etc.
 *   - price      : selling price in rupees
 *   - rating     : customer rating out of 5
 *   - stock      : how many are available in warehouse
 *   - salesCount : how many units have been sold (for Top-K)
 * ============================================================
 */
public class Product {

    // ---- fields (data stored inside each product) ----
    private String productId;
    private String name;
    private String category;
    private double price;
    private double rating;
    private int    stock;
    private int    salesCount;   // used by the Top-K heap

    // ---- Constructor: called when we create a new Product ----
    public Product(String productId, String name, String category,
                   double price, double rating, int stock) {
        this.productId  = productId;
        this.name       = name;
        this.category   = category;
        this.price      = price;
        this.rating     = rating;
        this.stock      = stock;
        this.salesCount = 0;      // starts at 0 when product is added
    }

    // ---- Getters: read the values ----
    public String getProductId()  { return productId; }
    public String getName()       { return name; }
    public String getCategory()   { return category; }
    public double getPrice()      { return price; }
    public double getRating()     { return rating; }
    public int    getStock()      { return stock; }
    public int    getSalesCount() { return salesCount; }

    // ---- Setters / updaters ----
    public void setPrice(double p)  { this.price = p; }
    public void setStock(int s)     { this.stock = s; }

    // Called when someone buys this product
    public void decrementStock(int qty) { this.stock      -= qty; }
    public void incrementSales(int qty) { this.salesCount += qty; }

    // ---- toString: how the product looks when printed ----
    @Override
    public String toString() {
        return String.format(
            "[%s] %-30s | %s | Rs.%.0f | Rating: %.1f/5 | Stock: %d",
            productId, name, category, price, rating, stock
        );
    }
}
