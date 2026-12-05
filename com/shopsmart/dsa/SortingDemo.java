package com.shopsmart.dsa;

import com.shopsmart.model.Product;
import java.util.*;

/*
 * ============================================================
 *  ALGORITHMS: Sorting & Searching  (CO1 + CO2)
 * ============================================================
 *
 *  CO1 — COMPLEXITY ANALYSIS
 *  --------------------------
 *  Every algorithm has a "time complexity" — how it scales
 *  as input size n grows.
 *
 *  Big-O Notation (worst case):
 *   O(1)      — constant: always takes same time (HashMap get)
 *   O(log n)  — logarithmic: halves search space each step (Binary Search)
 *   O(n)      — linear: checks every item once (Linear Search)
 *   O(n log n)— typical for good sorting algorithms (TimSort)
 *   O(n^2)    — quadratic: nested loops, slow for large n (Bubble Sort)
 *
 *  CO2 — SORTING ALGORITHMS IMPLEMENTED HERE:
 *  -------------------------------------------
 *  1. BUBBLE SORT  O(n^2) — simple but slow
 *  2. SELECTION SORT O(n^2) — similar slowness
 *  3. TIMSORT (Arrays.sort) O(n log n) — Java's built-in fast sort
 *
 *  We sort Product objects by PRICE and by RATING.
 * ============================================================
 */
public class SortingDemo {

    /*
     * BUBBLE SORT by Price  O(n^2)
     * --------------------------------
     * Idea: Compare adjacent elements, swap if in wrong order.
     * Repeat until no swaps needed (array is sorted).
     *
     * Each "pass" bubbles the LARGEST element to the right end.
     *
     * Visual (4 elements: 50, 20, 40, 10):
     *  Pass 1: 20,40,10,50  (50 bubbled to end)
     *  Pass 2: 20,10,40,50  (40 bubbled)
     *  Pass 3: 10,20,40,50  (sorted!)
     *
     * Time: O(n^2) because of two nested loops.
     */
    public static Product[] bubbleSortByPrice(List<Product> products) {
        Product[] arr = products.toArray(new Product[0]);
        int n = arr.length;
        int swaps = 0;

        long startTime = System.nanoTime();

        for (int i = 0; i < n - 1; i++) {
            // After pass i, the last i elements are already sorted
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].getPrice() > arr[j + 1].getPrice()) {
                    // SWAP arr[j] and arr[j+1]
                    Product temp = arr[j];
                    arr[j]       = arr[j + 1];
                    arr[j + 1]   = temp;
                    swaps++;
                }
            }
        }

        long endTime = System.nanoTime();
        System.out.printf("    [Bubble Sort] n=%d | Swaps: %d | Time: %d ns | Complexity: O(n^2)%n",
                n, swaps, (endTime - startTime));
        return arr;
    }

    /*
     * SELECTION SORT by Price  O(n^2)
     * -----------------------------------
     * Idea: Find the MINIMUM element in unsorted portion,
     *       then place it at the beginning of unsorted portion.
     *
     * Visual (5 elements: 30, 10, 50, 20, 40):
     *  Step 1: Min of whole array = 10 → swap with pos 0 → [10, 30, 50, 20, 40]
     *  Step 2: Min from pos 1 = 20 → swap with pos 1    → [10, 20, 50, 30, 40]
     *  Step 3: Min from pos 2 = 30 → swap with pos 2    → [10, 20, 30, 50, 40]
     *  Step 4: Min from pos 3 = 40 → swap with pos 3    → [10, 20, 30, 40, 50]
     */
    public static Product[] selectionSortByPrice(List<Product> products) {
        Product[] arr = products.toArray(new Product[0]);
        int n = arr.length;
        int swaps = 0;

        long startTime = System.nanoTime();

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;  // assume current position is minimum
            for (int j = i + 1; j < n; j++) {
                if (arr[j].getPrice() < arr[minIndex].getPrice()) {
                    minIndex = j;  // found a smaller element
                }
            }
            // Swap minimum to position i
            if (minIndex != i) {
                Product temp   = arr[i];
                arr[i]         = arr[minIndex];
                arr[minIndex]  = temp;
                swaps++;
            }
        }

        long endTime = System.nanoTime();
        System.out.printf("    [Selection Sort] n=%d | Swaps: %d | Time: %d ns | Complexity: O(n^2)%n",
                n, swaps, (endTime - startTime));
        return arr;
    }

    /*
     * TIMSORT (Java Arrays.sort)  O(n log n)
     * ------------------------------------------
     * Java's built-in sort is called TimSort.
     * It combines Merge Sort + Insertion Sort.
     * This is the fastest general-purpose sort in practice.
     */
    public static Product[] timSortByPrice(List<Product> products) {
        Product[] arr = products.toArray(new Product[0]);

        long startTime = System.nanoTime();
        Arrays.sort(arr, (a, b) -> Double.compare(a.getPrice(), b.getPrice()));
        long endTime = System.nanoTime();

        System.out.printf("    [TimSort]        n=%d |          Time: %d ns | Complexity: O(n log n)%n",
                arr.length, (endTime - startTime));
        return arr;
    }

    // Sort by rating (highest first) using TimSort
    public static Product[] sortByRating(List<Product> products) {
        Product[] arr = products.toArray(new Product[0]);

        long startTime = System.nanoTime();
        Arrays.sort(arr, (a, b) -> Double.compare(b.getRating(), a.getRating()));
        long endTime = System.nanoTime();

        System.out.printf("    [Rating Sort]    n=%d |          Time: %d ns | Complexity: O(n log n)%n",
                arr.length, (endTime - startTime));
        return arr;
    }

    // Pretty-print sorted array
    public static void printSorted(Product[] arr, String label) {
        System.out.println("\n    Results - " + label + ":");
        System.out.println("    " + "-".repeat(60));
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("    %2d. %-28s Rs.%7.0f | Rating: %.1f%n",
                    i + 1, arr[i].getName(), arr[i].getPrice(), arr[i].getRating());
        }
    }
}
