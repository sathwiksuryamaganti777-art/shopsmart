package com.shopsmart.dsa;

import com.shopsmart.model.Order;

/*
 * ============================================================
 *  DATA STRUCTURE: Queue (FIFO)  (CO4)
 * ============================================================
 *
 *  WHAT IS A QUEUE?
 *  ----------------
 *  A Queue works like a line at a billing counter:
 *   - People JOIN at the BACK     --> ENQUEUE
 *   - People LEAVE from the FRONT --> DEQUEUE
 *
 *  This is called FIFO — First In, First Out.
 *
 *  USE CASE: ORDER FULFILLMENT
 *  ----------------------------
 *  Orders are processed in the sequence they arrive.
 *  The FIRST order placed is the FIRST to be fulfilled.
 *
 *  Visual:
 *    FRONT                               BACK
 *     |                                   |
 *    [ORD-1001] [ORD-1002] [ORD-1003] <--new orders join here
 *      ^ processed first
 *
 *  IMPLEMENTATION: Array-based Queue
 *  -----------------------------------
 *  We use:
 *    front = index of the item to dequeue next
 *    rear  = index where the next item will be enqueued
 *    size  = number of items currently in queue
 *
 *  TIME COMPLEXITY:
 *   enqueue : O(1)
 *   dequeue : O(1)
 *   peek    : O(1)
 * ============================================================
 */
public class OrderFulfillmentQueue {

    private static final int CAPACITY = 100;
    private Order[] queue;   // array to store orders
    private int front;       // index of the front element
    private int rear;        // index of the last element
    private int size;        // current number of elements

    public OrderFulfillmentQueue() {
        queue = new Order[CAPACITY];
        front = 0;
        rear  = -1;
        size  = 0;
    }

    /*
     * ENQUEUE — add order at the back
     * rear moves forward by 1
     */
    public void enqueue(Order order) {
        if (size == CAPACITY) {
            System.out.println("    [Queue] Queue is full! Cannot add more orders.");
            return;
        }
        rear++;               // move rear forward
        queue[rear] = order;  // place order at new rear
        size++;
        System.out.println("    [Queue] Enqueued: " + order.getOrderId()
                + " (Priority: " + order.getPriority() + ")");
    }

    /*
     * DEQUEUE — remove and return the front order
     * front moves forward by 1
     */
    public Order dequeue() {
        if (isEmpty()) {
            System.out.println("    [Queue] No orders waiting to be fulfilled.");
            return null;
        }
        Order frontOrder = queue[front];  // get front order
        queue[front]     = null;          // free the slot
        front++;                          // move front forward
        size--;
        System.out.println("    [Queue] Dequeued for processing: " + frontOrder.getOrderId());
        return frontOrder;
    }

    // PEEK — look at front without removing
    public Order peek() {
        if (isEmpty()) return null;
        return queue[front];
    }

    public boolean isEmpty() { return size == 0; }
    public int     size()    { return size; }

    // Display everything currently waiting in the queue
    public void display() {
        if (isEmpty()) {
            System.out.println("    [Queue] No pending orders in fulfillment queue.");
            return;
        }
        System.out.println("    Fulfillment Queue (" + size + " orders waiting):");
        for (int i = front; i <= rear; i++) {
            if (queue[i] != null) {
                System.out.println("      " + (i - front + 1) + ". " + queue[i]);
            }
        }
    }
}
