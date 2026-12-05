package com.shopsmart.model;

/*
 * ============================================================
 *  CLASS: CartItem
 * ============================================================
 *  Represents ONE item inside a customer's shopping cart.
 *  Example: "Samsung Galaxy S24 x 2 @ Rs.74999 each"
 *
 *  This is the DATA stored inside each Linked List node.
 * ============================================================
 */
public class CartItem {

    private String productId;
    private String productName;
    private int    quantity;
    private double unitPrice;

    public CartItem(String productId, String productName,
                    int quantity, double unitPrice) {
        this.productId   = productId;
        this.productName = productName;
        this.quantity    = quantity;
        this.unitPrice   = unitPrice;
    }

    // Getters
    public String getProductId()   { return productId; }
    public String getProductName() { return productName; }
    public int    getQuantity()    { return quantity; }
    public double getUnitPrice()   { return unitPrice; }

    // subtotal = quantity * unitPrice
    public double getSubtotal() { return quantity * unitPrice; }

    @Override
    public String toString() {
        return String.format("  %-30s x%-3d @ Rs.%-8.0f = Rs.%.0f",
            productName, quantity, unitPrice, getSubtotal());
    }
}
