package com.shopsmart.dsa;

import com.shopsmart.model.CartItem;
import java.util.ArrayList;

/*
 * ============================================================
 *  DATA STRUCTURE: Singly Linked List  (CO3)
 * ============================================================
 *
 *  WHAT IS A LINKED LIST?
 *  ----------------------
 *  A Linked List is a chain of "nodes". Each node holds:
 *    1. Some DATA  (here: a CartItem)
 *    2. A POINTER to the NEXT node
 *
 *  Imagine a treasure hunt where each clue points to the next:
 *
 *    HEAD
 *     |
 *    [iPhone x1] --> [Jeans x2] --> [Book x1] --> null
 *
 *  Unlike an array, nodes are NOT stored next to each other
 *  in memory — they are linked by pointers.
 *
 *  WHY USE IT FOR CART?
 *  ---------------------
 *  - Adding/removing items is easy (just change pointers)
 *  - Cart size can grow/shrink dynamically
 *  - No wasted space like a fixed-size array
 *
 *  OPERATIONS & TIME COMPLEXITY:
 *  ------------------------------
 *   Add at end  : O(n) — walk to last node, then attach
 *   Remove      : O(n) — walk to find the node, then unlink
 *   Display all : O(n) — visit every node once
 * ============================================================
 */
public class CartLinkedList {

    /*
     * ---- INNER CLASS: Node ----
     * Each Node is one "link" in the chain.
     * It stores one CartItem and a pointer to the next node.
     */
    private static class Node {
        CartItem data;   // the actual cart item
        Node     next;   // pointer to next node (null if last)

        Node(CartItem data) {
            this.data = data;
            this.next = null;
        }
    }

    // head = the first node in the chain (null if cart is empty)
    private Node head;
    private int  size;

    // Constructor — start with empty cart
    public CartLinkedList() {
        head = null;
        size = 0;
    }

    /*
     * ADD ITEM TO CART
     * ----------------
     * Step 1: Create a new node
     * Step 2: If cart is empty, make it the head
     * Step 3: Otherwise, walk to the LAST node and attach there
     *
     * Visualisation (adding "Book"):
     *  Before: [iPhone] --> [Jeans] --> null
     *  After:  [iPhone] --> [Jeans] --> [Book] --> null
     */
    public void addItem(CartItem item) {
        Node newNode = new Node(item);    // Step 1

        if (head == null) {               // Step 2 — empty cart
            head = newNode;
        } else {
            Node current = head;          // Step 3 — walk to end
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;       // attach new node at end
        }
        size++;
        System.out.println("    [Cart] Added : " + item.getProductName()
                + "  x" + item.getQuantity());
    }

    /*
     * REMOVE ITEM FROM CART  (by productId)
     * --------------------------------------
     * Step 1: Check if cart is empty
     * Step 2: If the HEAD itself matches, move head forward
     * Step 3: Otherwise, walk until we find the node BEFORE the match
     * Step 4: Skip over the matched node (unlink it)
     *
     * Visualisation (removing "Jeans"):
     *  Before: [iPhone] --> [Jeans] --> [Book] --> null
     *  After:  [iPhone] --> [Book]  --> null
     */
    public boolean removeItem(String productId) {
        if (head == null) {
            System.out.println("    [Cart] Cart is already empty.");
            return false;
        }

        // Step 2 — head itself is the target
        if (head.data.getProductId().equals(productId)) {
            System.out.println("    [Cart] Removed: " + head.data.getProductName());
            head = head.next;
            size--;
            return true;
        }

        // Step 3 — search from second node onward
        Node current = head;
        while (current.next != null) {
            if (current.next.data.getProductId().equals(productId)) {
                // Step 4 — unlink the found node
                System.out.println("    [Cart] Removed: " + current.next.data.getProductName());
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        System.out.println("    [Cart] Product not found in cart: " + productId);
        return false;
    }

    /*
     * DISPLAY ALL ITEMS
     * -----------------
     * Walk from head to null, printing each node's data.
     */
    public void display() {
        if (head == null) {
            System.out.println("    Cart is empty.");
            return;
        }
        Node current = head;
        int i = 1;
        while (current != null) {
            System.out.println("    " + i + ". " + current.data);
            current = current.next;
            i++;
        }
        System.out.printf("    %s%n", "-".repeat(55));
        System.out.printf("    CART TOTAL : Rs.%.0f%n", getTotal());
    }

    // Calculate total price by walking the list
    public double getTotal() {
        double total = 0;
        Node current = head;
        while (current != null) {
            total   += current.data.getSubtotal();
            current  = current.next;
        }
        return total;
    }

    // Returns all items as an ArrayList (used when placing an order)
    public ArrayList<CartItem> getAllItems() {
        ArrayList<CartItem> list = new ArrayList<>();
        Node current = head;
        while (current != null) {
            list.add(current.data);
            current = current.next;
        }
        return list;
    }

    // Empty the cart by setting head to null
    public void clear() {
        head = null;
        size = 0;
    }

    public boolean isEmpty() { return head == null; }
    public int     getSize() { return size; }
}
