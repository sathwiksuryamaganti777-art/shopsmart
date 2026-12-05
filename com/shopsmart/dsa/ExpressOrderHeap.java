package com.shopsmart.dsa;

import com.shopsmart.model.Order;
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.ArrayList;

/*
 * ============================================================
 *  DATA STRUCTURE: Heap / Priority Queue  (CO5)
 * ============================================================
 *
 *  WHAT IS A HEAP?
 *  ----------------
 *  A Heap is a special Binary Tree where:
 *   MAX-HEAP: Parent is always GREATER than its children
 *             The LARGEST element is always at the ROOT (top)
 *   MIN-HEAP: Parent is always SMALLER than its children
 *             The SMALLEST element is always at the ROOT (top)
 *
 *  WHAT IS A PRIORITY QUEUE?
 *  --------------------------
 *  A Priority Queue is like a Queue, but instead of FIFO,
 *  elements are dequeued by PRIORITY (highest priority first).
 *
 *  Internally, Java's PriorityQueue uses a MIN-HEAP.
 *  We reverse the comparator to get MAX-HEAP behaviour.
 *
 *  USE CASE: EXPRESS DELIVERY ORDERS
 *  -----------------------------------
 *  Priority levels: SAME_DAY (2) > EXPRESS (1) > STANDARD (0)
 *  No matter what order they arrive, SAME_DAY is always
 *  dispatched first.
 *
 *  Example:
 *    Insert: ORD-A (STANDARD), ORD-B (SAME_DAY), ORD-C (EXPRESS)
 *    Extract 1: ORD-B (SAME_DAY) -- highest priority
 *    Extract 2: ORD-C (EXPRESS)
 *    Extract 3: ORD-A (STANDARD)
 *
 *  Heap tree structure (conceptual):
 *              SAME_DAY
 *             /        \
 *         EXPRESS    STANDARD
 *
 *  TIME COMPLEXITY:
 *   insert      : O(log n) — bubble up to correct position
 *   extractMax  : O(log n) — replace root, bubble down
 *   peek        : O(1)
 * ============================================================
 */
public class ExpressOrderHeap {

    /*
     * Java's PriorityQueue is a MIN-heap by default.
     * We pass a Comparator that reverses the order
     * so the HIGHEST priority order comes out first.
     *
     * getPriority().ordinal() returns:
     *   STANDARD = 0, EXPRESS = 1, SAME_DAY = 2
     * We compare b - a (descending) to get max-heap behavior.
     */
    private PriorityQueue<Order> heap;

    public ExpressOrderHeap() {
        heap = new PriorityQueue<>(
            Comparator.comparingInt(o -> -(o.getPriority().ordinal()))
        );
    }

    // INSERT — add an order; heap auto-arranges by priority  O(log n)
    public void insert(Order order) {
        heap.offer(order);
        System.out.println("    [Heap] Inserted: " + order.getOrderId()
                + " | Priority: " + order.getPriority());
    }

    // EXTRACT MAX — remove and return highest-priority order  O(log n)
    public Order extractMax() {
        if (heap.isEmpty()) {
            System.out.println("    [Heap] No orders in priority queue.");
            return null;
        }
        Order top = heap.poll();
        System.out.println("    [Heap] Dispatching highest priority order: "
                + top.getOrderId() + " [" + top.getPriority() + "]");
        return top;
    }

    // PEEK — see next order without removing  O(1)
    public Order peekTop() { return heap.peek(); }

    public boolean isEmpty() { return heap.isEmpty(); }
    public int     size()    { return heap.size(); }

    // Display all orders (sorted by priority, highest first)
    public void display() {
        if (heap.isEmpty()) {
            System.out.println("    [Heap] Priority queue is empty.");
            return;
        }
        // Copy heap to a list and sort for display
        ArrayList<Order> sorted = new ArrayList<>(heap);
        sorted.sort(Comparator.comparingInt(o -> -(o.getPriority().ordinal())));

        System.out.println("    Priority Queue (" + heap.size() + " orders):");
        System.out.println("    [Highest Priority First]");
        for (int i = 0; i < sorted.size(); i++) {
            Order o = sorted.get(i);
            System.out.printf("    %d. [%-9s] %s | Rs.%.0f%n",
                    i + 1, o.getPriority(), o.getOrderId(), o.getTotalAmount());
        }
    }
}
