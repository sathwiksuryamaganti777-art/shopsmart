package com.shopsmart.dsa;

import java.util.Stack;

/*
 * ============================================================
 *  DATA STRUCTURE: Stack for Order Processing Rollback  (CO4)
 * ============================================================
 *
 *  USE CASE 2 OF STACK: ORDER PROCESSING ROLLBACK
 *  ------------------------------------------------
 *  When an order is processed, it goes through STEPS:
 *    Step 1: Payment Verified
 *    Step 2: Inventory Reserved
 *    Step 3: Order Confirmed
 *    Step 4: Invoice Generated
 *    Step 5: Dispatched
 *
 *  Each step is PUSHED onto the stack.
 *  If something goes wrong (e.g. payment fails),
 *  we ROLLBACK by POPPING and reversing each step one by one.
 *
 *  Because we ROLLBACK in REVERSE order, LIFO is perfect here!
 *
 *  Stack after 3 steps:
 *    [PAYMENT_VERIFIED] [INVENTORY_RESERVED] [ORDER_CONFIRMED]
 *                                                   ^ top
 *  On rollback:
 *    Pop ORDER_CONFIRMED  -> reverse it
 *    Pop INVENTORY_RESERVED -> reverse it
 *    Pop PAYMENT_VERIFIED -> reverse it
 *
 *  NOTE: Here we use Java's built-in java.util.Stack class
 *  (so you can see how the standard library version works too)
 * ============================================================
 */
public class OrderRollbackStack {

    // All the processing steps
    public enum Step {
        PAYMENT_VERIFIED,
        INVENTORY_RESERVED,
        ORDER_CONFIRMED,
        INVOICE_GENERATED,
        DISPATCHED
    }

    // Java's built-in Stack (uses Vector internally)
    private Stack<Step> stack;
    private String      orderId;

    public OrderRollbackStack(String orderId) {
        this.orderId = orderId;
        this.stack   = new Stack<>();
    }

    // Record that a step was completed
    public void pushStep(Step step) {
        stack.push(step);
        System.out.println("    [Processing] Step done: " + step);
    }

    /*
     * ROLLBACK: undo all steps in reverse order
     * pop() gives us the LAST step first (LIFO)
     */
    public void rollback() {
        if (stack.isEmpty()) {
            System.out.println("    [Rollback] No steps to undo for Order " + orderId);
            return;
        }
        System.out.println("    [Rollback] Rolling back Order " + orderId + "...");
        while (!stack.isEmpty()) {
            Step step = stack.pop();
            System.out.println("    [Rollback] Reversing step: " + step);
        }
        System.out.println("    [Rollback] Order " + orderId + " fully rolled back.");
    }

    public void showProgress() {
        System.out.println("    Processing steps completed for Order [" + orderId + "]:");
        if (stack.isEmpty()) {
            System.out.println("      (none yet)");
        } else {
            // Print from bottom to top (step 1 first)
            for (int i = 0; i < stack.size(); i++) {
                System.out.println("      " + (i+1) + ". " + stack.get(i) + "  [Done]");
            }
        }
    }

    public boolean isEmpty() { return stack.isEmpty(); }
    public int     steps()   { return stack.size(); }
}
