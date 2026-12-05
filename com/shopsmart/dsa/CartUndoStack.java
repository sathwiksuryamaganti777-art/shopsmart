package com.shopsmart.dsa;

import com.shopsmart.model.CartItem;

/*
 * ============================================================
 *  DATA STRUCTURE: Stack  (CO4)
 * ============================================================
 *
 *  WHAT IS A STACK?
 *  ----------------
 *  A Stack works like a stack of plates:
 *   - You can only ADD a plate on TOP       --> PUSH
 *   - You can only REMOVE the top plate     --> POP
 *   - You can only LOOK at the top plate    --> PEEK
 *
 *  This is called LIFO — Last In, First Out.
 *
 *  USE CASE 1: UNDO CART ACTIONS
 *  ------------------------------
 *  Every time the user adds or removes a cart item,
 *  we PUSH that action onto the stack.
 *  If they press "Undo", we POP the last action and REVERSE it.
 *
 *  Example:
 *    Add iPhone    → push("ADD, iPhone")
 *    Add Headphones→ push("ADD, Headphones")
 *    Undo          → pop() gives "ADD, Headphones" → remove it from cart
 *    Undo          → pop() gives "ADD, iPhone"     → remove it from cart
 *
 *  Stack view (top is rightmost):
 *    [] -> [ADD iPhone] -> [ADD Headphones]
 *                                ^ top
 *
 *  IMPLEMENTATION: Array-based stack
 *  -----------------------------------
 *  We use a fixed-size array and a variable 'top'
 *  that tracks which index is the current top.
 *   top = -1   means stack is EMPTY
 *   top = 0    means one item is stored at index 0
 *
 *  TIME COMPLEXITY:
 *   push : O(1)
 *   pop  : O(1)
 *   peek : O(1)
 * ============================================================
 */
public class CartUndoStack {

    // We record WHAT action was done and WHICH item it affected
    public enum ActionType { ADD, REMOVE }

    public static class Action {
        public ActionType type;
        public CartItem   item;

        public Action(ActionType type, CartItem item) {
            this.type = type;
            this.item = item;
        }

        @Override
        public String toString() {
            return type + " --> " + item.getProductName() + " x" + item.getQuantity();
        }
    }

    private static final int MAX = 50;  // maximum undo history
    private Action[] stack;             // the array holding actions
    private int      top;               // index of the topmost item

    public CartUndoStack() {
        stack = new Action[MAX];
        top   = -1;   // -1 means empty
    }

    /*
     * PUSH — add an action to the top of the stack
     * If array is full, we cannot push more.
     */
    public void push(Action action) {
        if (top == MAX - 1) {
            System.out.println("    [Stack] Undo history is full!");
            return;
        }
        top++;              // move top up by 1
        stack[top] = action;  // store at new top
    }

    /*
     * POP — remove and return the top action
     * Returns null if stack is empty.
     */
    public Action pop() {
        if (isEmpty()) {
            System.out.println("    [Stack] Nothing left to undo.");
            return null;
        }
        Action topAction = stack[top];  // remember top item
        stack[top] = null;              // clear the slot
        top--;                          // move top down by 1
        return topAction;
    }

    /*
     * PEEK — look at top without removing it
     */
    public Action peek() {
        if (isEmpty()) return null;
        return stack[top];
    }

    public boolean isEmpty() { return top == -1; }
    public int     size()    { return top + 1; }

    // Show full undo history (top to bottom)
    public void displayHistory() {
        if (isEmpty()) {
            System.out.println("    No cart actions recorded yet.");
            return;
        }
        System.out.println("    Cart Action History (most recent first):");
        for (int i = top; i >= 0; i--) {
            System.out.println("      " + (top - i + 1) + ". " + stack[i]);
        }
    }
}
