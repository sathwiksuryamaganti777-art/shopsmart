package com.shopsmart.dsa;

import com.shopsmart.model.Order;

/*
 * ============================================================
 *  DATA STRUCTURE: Linked List for Order History  (CO3)
 * ============================================================
 *
 *  WHY A LINKED LIST FOR ORDER HISTORY?
 *  -------------------------------------
 *  Every time a customer places an order, we ADD it to the
 *  FRONT of the list. This way, the most recent order always
 *  appears first — just like a "recent orders" page.
 *
 *  Adding at front = O(1) — very fast!
 *
 *  Visual (customer places 3 orders over time):
 *
 *   After Order 1:   [ORD-1001] --> null
 *   After Order 2:   [ORD-1002] --> [ORD-1001] --> null
 *   After Order 3:   [ORD-1003] --> [ORD-1002] --> [ORD-1001] --> null
 *                      ^ most recent                  ^ oldest
 * ============================================================
 */
public class OrderHistoryList {

    // Each node holds one Order
    private static class Node {
        Order data;
        Node  next;
        Node(Order data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private int  count;

    public OrderHistoryList() {
        head  = null;
        count = 0;
    }

    /*
     * ADD ORDER AT FRONT  O(1)
     * No need to walk to the end — just update head.
     *
     * Before: [ORD-1001] --> null
     * Step 1: newNode.next = head   => [ORD-1002] --> [ORD-1001]
     * Step 2: head = newNode        => head points to ORD-1002
     */
    public void addOrder(Order order) {
        Node newNode = new Node(order);
        newNode.next = head;    // link new node to old head
        head = newNode;         // new node becomes the head
        count++;
    }

    // Display all orders (most recent first)
    public void display() {
        if (head == null) {
            System.out.println("    No order history yet.");
            return;
        }
        Node current = head;
        int  i       = 1;
        while (current != null) {
            System.out.println("    " + i + ". " + current.data);
            current = current.next;
            i++;
        }
    }

    public int getCount() { return count; }
}
