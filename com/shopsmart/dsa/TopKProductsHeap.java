package com.shopsmart.dsa;

import com.shopsmart.model.Product;
import java.util.*;

/*
 * ============================================================
 *  DATA STRUCTURE: Min-Heap for Top-K Products  (CO5)
 * ============================================================
 *
 *  WHAT IS THE TOP-K PROBLEM?
 *  ---------------------------
 *  Find the K most-sold products from a large catalog.
 *
 *  NAIVE APPROACH: Sort all products by sales, take top K.
 *  Problem: O(n log n) — slow for large catalogs.
 *
 *  HEAP APPROACH (smarter):
 *  -------------------------
 *  Use a MIN-HEAP of size K.
 *  The heap always stores the K best products seen so far.
 *  The ROOT (minimum) is the WEAKEST of the top-K group.
 *
 *  Algorithm:
 *    For each product p:
 *      If heap has < K items → just insert p
 *      Else if p.sales > heap.peek().sales:
 *           → remove the weakest (root), insert p
 *      Else → skip p (not good enough for top K)
 *
 *  Example (K=3):
 *    Products: A(100), B(50), C(200), D(80), E(300)
 *    After A: heap = [A(100)]
 *    After B: heap = [B(50), A(100)]
 *    After C: heap = [B(50), A(100), C(200)]  -- heap full
 *    D(80) > B(50)? Yes → remove B, add D: [D(80), A(100), C(200)]
 *    E(300) > D(80)? Yes → remove D, add E: [A(100), E(300), C(200)]
 *    Final Top-3: A(100), C(200), E(300)  [sorted: E, C, A]
 *
 *  WHY MIN-HEAP AND NOT MAX-HEAP?
 *  --------------------------------
 *  The min-heap root tells us the WEAKEST product in our top-K.
 *  When a new product arrives, we compare it with the weakest.
 *  If it's better, we swap. This way we never keep bad products.
 *
 *  TIME COMPLEXITY:
 *   Per product : O(log K)   -- much better than O(n log n)
 *   Total       : O(n log K)
 * ============================================================
 */
public class TopKProductsHeap {

    private int k;
    // MIN-heap sorted by salesCount (smallest sales at root)
    private PriorityQueue<Product> minHeap;

    public TopKProductsHeap(int k) {
        this.k = k;
        // Comparator: sort by salesCount ascending (min-heap)
        this.minHeap = new PriorityQueue<>(
            Comparator.comparingInt(Product::getSalesCount)
        );
    }

    // Process one product — decide if it belongs in top-K
    public void offer(Product p) {
        if (minHeap.size() < k) {
            // Heap not full yet — add no matter what
            minHeap.offer(p);
        } else if (p.getSalesCount() > minHeap.peek().getSalesCount()) {
            // p is better than the current weakest — swap
            minHeap.poll();   // remove weakest
            minHeap.offer(p); // add p
        }
        // else: p's sales are too low, skip it
    }

    // Returns Top-K products sorted by sales (highest first)
    public List<Product> getTopK() {
        List<Product> result = new ArrayList<>(minHeap);
        result.sort((a, b) -> Integer.compare(b.getSalesCount(), a.getSalesCount()));
        return result;
    }

    public void display() {
        List<Product> topList = getTopK();
        System.out.println("    Top-" + k + " Best Selling Products:");
        System.out.println("    " + "-".repeat(55));
        if (topList.isEmpty()) {
            System.out.println("    No sales data yet.");
            return;
        }
        for (int i = 0; i < topList.size(); i++) {
            Product p = topList.get(i);
            System.out.printf("    %d. %-28s | Sales: %4d | Rs.%.0f%n",
                    i + 1, p.getName(), p.getSalesCount(), p.getPrice());
        }
    }
}
