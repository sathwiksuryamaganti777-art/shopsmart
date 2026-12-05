package com.shopsmart.model;

import java.util.ArrayList;

/*
 * ============================================================
 *  CLASS: Order
 * ============================================================
 *  Represents a customer's placed order.
 *
 *  An order has:
 *   - orderId      : unique ID like "ORD-1001"
 *   - customerId   : who placed the order
 *   - items        : list of CartItems in the order
 *   - totalAmount  : total bill
 *   - status       : PENDING -> SHIPPED -> DELIVERED
 *   - priority     : STANDARD, EXPRESS, or SAME_DAY
 *                    (used by the Priority Queue / Heap)
 * ============================================================
 */
public class Order {

    /*
     * enum = a fixed set of named constants
     * Instead of writing "STANDARD", "EXPRESS" as plain strings,
     * we use enums so the compiler catches typos.
     */
    public enum Status   { PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED }
    public enum Priority { STANDARD, EXPRESS, SAME_DAY }

    private String          orderId;
    private String          customerId;
    private ArrayList<CartItem> items;
    private double          totalAmount;
    private Status          status;
    private Priority        priority;
    private String          deliveryAddress;

    // Constructor
    public Order(String orderId, String customerId,
                 String deliveryAddress, Priority priority) {
        this.orderId          = orderId;
        this.customerId       = customerId;
        this.deliveryAddress  = deliveryAddress;
        this.priority         = priority;
        this.status           = Status.PENDING;
        this.items            = new ArrayList<>();
        this.totalAmount      = 0;
    }

    // Add one item to the order and update total
    public void addItem(CartItem item) {
        items.add(item);
        totalAmount += item.getSubtotal();
    }

    // Getters
    public String              getOrderId()         { return orderId; }
    public String              getCustomerId()      { return customerId; }
    public ArrayList<CartItem> getItems()           { return items; }
    public double              getTotalAmount()     { return totalAmount; }
    public Status              getStatus()          { return status; }
    public Priority            getPriority()        { return priority; }
    public String              getDeliveryAddress() { return deliveryAddress; }

    public void setStatus(Status s) { this.status = s; }

    @Override
    public String toString() {
        return String.format(
            "Order[%s] | Customer: %s | Items: %d | Total: Rs.%.0f | Priority: %-9s | Status: %s",
            orderId, customerId, items.size(), totalAmount, priority, status
        );
    }
}
