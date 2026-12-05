package com.shopsmart.dsa;

/*
 * ============================================================
 *  DATA STRUCTURE: Circular Queue  (CO4)
 * ============================================================
 *
 *  WHAT IS A CIRCULAR QUEUE?
 *  --------------------------
 *  A Circular Queue is like a normal Queue, BUT:
 *  When rear reaches the END of the array, it WRAPS AROUND
 *  back to index 0 (if there is space there).
 *
 *  Normal Queue Problem: even after dequeueing, space at front
 *  gets wasted because rear can't go back.
 *
 *  Circular Queue Solution: rear wraps around!
 *  Formula: rear = (rear + 1) % capacity
 *
 *  Visual (capacity = 4):
 *
 *   Indices:  [0]       [1]       [2]       [3]
 *             [09-11]   [11-13]   [13-15]   [15-17]
 *              ^front                         ^rear
 *
 *  After releasing slot 0 (front moves), and adding new slot:
 *   Indices:  [0]       [1]       [2]       [3]
 *             [FREE]    [11-13]   [13-15]   [15-17]
 *              ^(freed)  ^front                ^rear
 *  Next enqueue wraps to index 0:
 *   Indices:  [17-19]   [11-13]   [13-15]   [15-17]
 *              ^rear     ^front
 *
 *  USE CASE: DELIVERY SLOTS
 *  -------------------------
 *  We have 6 time slots in a day. As deliveries complete,
 *  slots are freed and can be reused. Circular queue
 *  manages this rotation efficiently.
 *
 *  TIME COMPLEXITY:
 *   assign  (enqueue) : O(1)
 *   release (dequeue) : O(1)
 * ============================================================
 */
public class DeliveryCircularQueue {

    // Each slot has a time window and the order assigned to it
    private static class Slot {
        String timeWindow;   // e.g. "09:00 - 11:00"
        String orderId;      // null if slot is free

        Slot(String timeWindow) {
            this.timeWindow = timeWindow;
            this.orderId    = null;
        }
    }

    private Slot[] slots;
    private int    front;
    private int    rear;
    private int    size;
    private int    capacity;

    public DeliveryCircularQueue(int capacity) {
        this.capacity = capacity;
        this.slots    = new Slot[capacity];
        this.front    = 0;
        this.rear     = -1;
        this.size     = 0;

        // Pre-fill with today's delivery time windows
        String[] times = {
            "09:00-11:00", "11:00-13:00", "13:00-15:00",
            "15:00-17:00", "17:00-19:00", "19:00-21:00"
        };
        for (int i = 0; i < capacity && i < times.length; i++) {
            slots[i] = new Slot(times[i]);
        }
    }

    /*
     * ASSIGN SLOT to an order
     * rear wraps around using modulo arithmetic
     */
    public String assignSlot(String orderId) {
        if (isFull()) {
            System.out.println("    [CircularQ] All delivery slots are booked.");
            return null;
        }
        // Key formula: wrap rear around circularly
        rear = (rear + 1) % capacity;
        slots[rear].orderId = orderId;
        size++;
        String tw = slots[rear].timeWindow;
        System.out.println("    [CircularQ] Order " + orderId
                + " booked for slot: " + tw);
        return tw;
    }

    /*
     * RELEASE SLOT — delivery completed, slot is now free
     * front moves forward circularly
     */
    public void releaseSlot() {
        if (isEmpty()) {
            System.out.println("    [CircularQ] No slots currently in use.");
            return;
        }
        System.out.println("    [CircularQ] Delivery completed. Releasing slot: "
                + slots[front].timeWindow
                + " (Order: " + slots[front].orderId + ")");
        slots[front].orderId = null;  // free the slot
        front = (front + 1) % capacity;  // move front forward (wraps!)
        size--;
    }

    public boolean isFull()  { return size == capacity; }
    public boolean isEmpty() { return size == 0; }
    public int     getAvailableSlots() { return capacity - size; }

    // Show current status of all delivery slots
    public void display() {
        System.out.println("    Delivery Slots (Capacity: " + capacity + "):");
        System.out.println("    " + "-".repeat(45));
        for (int i = 0; i < capacity; i++) {
            String status = (slots[i].orderId != null)
                    ? "BOOKED  => " + slots[i].orderId
                    : "AVAILABLE";
            System.out.printf("    Slot %-14s : %s%n",
                    slots[i].timeWindow, status);
        }
        System.out.println("    Available: " + getAvailableSlots()
                + " | Booked: " + size);
    }
}
