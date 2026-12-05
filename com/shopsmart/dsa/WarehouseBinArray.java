package com.shopsmart.dsa;

/*
 * ============================================================
 *  DATA STRUCTURE: Array  (CO3)
 * ============================================================
 *
 *  WHAT IS AN ARRAY?
 *  ------------------
 *  An array stores elements in CONTIGUOUS memory locations.
 *  Each element is accessed using its INDEX (position number).
 *
 *  Example:   index:  [0]      [1]      [2]      ...
 *             value: [BIN-01] [BIN-02] [BIN-03]  ...
 *
 *  Arrays are great when:
 *   - Size is fixed / known in advance
 *   - You need fast access by position: O(1)
 *   - You want to search / sort sequentially
 *
 *  USE CASE: WAREHOUSE BINS
 *  -------------------------
 *  Our warehouse has 20 physical bins.
 *  Each bin can hold one product.
 *  Array index = physical bin position = O(1) access.
 *
 *  SEARCHING IN ARRAYS (CO2):
 *  ---------------------------
 *  1. LINEAR SEARCH O(n):
 *     Check each element one by one from left to right.
 *     Works on unsorted arrays.
 *
 *  2. BINARY SEARCH O(log n):
 *     Only works on SORTED arrays.
 *     Divide and conquer: check middle, go left or right.
 *     Much faster than linear for large arrays.
 * ============================================================
 */
public class WarehouseBinArray {

    private static final int TOTAL_BINS = 20;

    // Parallel arrays: index i represents BIN-(i+1)
    private String[] binNames;       // e.g. "BIN-01"
    private String[] productInBin;   // null = bin is empty
    private int[]    quantityInBin;

    public WarehouseBinArray() {
        binNames      = new String[TOTAL_BINS];
        productInBin  = new String[TOTAL_BINS];
        quantityInBin = new int[TOTAL_BINS];

        // Initialize all bins
        for (int i = 0; i < TOTAL_BINS; i++) {
            binNames[i]      = "BIN-" + String.format("%02d", i + 1);
            productInBin[i]  = null;   // null = empty
            quantityInBin[i] = 0;
        }
    }

    // Assign first available bin to a product
    public String assignBin(String productId, int qty) {
        for (int i = 0; i < TOTAL_BINS; i++) {
            if (productInBin[i] == null) {         // found empty bin
                productInBin[i]  = productId;
                quantityInBin[i] = qty;
                System.out.println("    [Warehouse] " + productId
                        + " --> " + binNames[i]);
                return binNames[i];
            }
        }
        System.out.println("    [Warehouse] ERROR: All bins are full!");
        return null;
    }

    /*
     * LINEAR SEARCH: Find which bin holds a product  O(n)
     * -------------------------------------------------------
     * Check every bin from index 0 to TOTAL_BINS-1.
     * Stop when we find the match.
     */
    public int linearSearch(String productId) {
        System.out.println("\n    [Linear Search] Searching for product: " + productId);
        System.out.println("    Checking bins one by one...");
        for (int i = 0; i < TOTAL_BINS; i++) {
            System.out.println("      Checking " + binNames[i] + "...");
            if (productId.equals(productInBin[i])) {
                System.out.println("    [Linear Search] FOUND at index " + i
                        + " (" + binNames[i] + ")  after " + (i+1) + " checks");
                return i;
            }
        }
        System.out.println("    [Linear Search] Product NOT found after "
                + TOTAL_BINS + " checks.");
        return -1;
    }

    /*
     * BINARY SEARCH: Find a bin by its name  O(log n)
     * -------------------------------------------------
     * Bins are already sorted ("BIN-01" to "BIN-20").
     * So we can use binary search on binNames[].
     *
     * Step 1: Set low=0, high=last index
     * Step 2: Find middle index
     * Step 3: If middle matches target → found!
     *         If target < middle → search LEFT half
     *         If target > middle → search RIGHT half
     * Step 4: Repeat until found or low > high
     */
    public int binarySearch(String targetBin) {
        System.out.println("\n    [Binary Search] Searching for bin: " + targetBin);
        int low = 0, high = TOTAL_BINS - 1, steps = 0;

        while (low <= high) {
            int mid = (low + high) / 2;
            steps++;
            System.out.println("      Step " + steps + ": Checking middle index "
                    + mid + " (" + binNames[mid] + ")");

            int cmp = binNames[mid].compareTo(targetBin);

            if (cmp == 0) {
                System.out.println("    [Binary Search] FOUND at index " + mid
                        + " in " + steps + " steps!");
                return mid;
            } else if (cmp < 0) {
                System.out.println("        " + binNames[mid] + " < " + targetBin
                        + " --> go RIGHT");
                low = mid + 1;
            } else {
                System.out.println("        " + binNames[mid] + " > " + targetBin
                        + " --> go LEFT");
                high = mid - 1;
            }
        }
        System.out.println("    [Binary Search] Bin NOT found after " + steps + " steps.");
        return -1;
    }

    // Display all warehouse bins
    public void display() {
        System.out.println("    Warehouse Bins (Total: " + TOTAL_BINS + "):");
        System.out.println("    " + "-".repeat(45));
        for (int i = 0; i < TOTAL_BINS; i++) {
            String content = (productInBin[i] != null)
                    ? "Product: " + productInBin[i] + " | Qty: " + quantityInBin[i]
                    : "[  EMPTY  ]";
            System.out.printf("    %-10s --> %s%n", binNames[i], content);
        }
        System.out.println("    Available bins: " + countFreeBins());
    }

    private int countFreeBins() {
        int free = 0;
        for (String s : productInBin) if (s == null) free++;
        return free;
    }

    public String getBinName(int index) {
        if (index < 0 || index >= TOTAL_BINS) return "N/A";
        return binNames[index];
    }
}
