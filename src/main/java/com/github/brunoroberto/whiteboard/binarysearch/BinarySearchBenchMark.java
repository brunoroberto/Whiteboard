package com.github.brunoroberto.whiteboard.binarysearch;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class BinarySearchBenchMark {

    static void main() {
        IO.println("Binary search!");

        // 1. Build large sorted dataset
        List<Integer> list = new ArrayList<>(1_000_000);
        for (int i = 0; i < 1_000_000; i++) {
            list.add(i);
        }

        Comparator<Integer> comparator = Comparator.naturalOrder();

        // 2. Warm-up
        for (int i = 0; i < 100_000; i++) {
            BinarySearcher.search(list, i, comparator);
        }

        // 3. Benchmark loop
        int runs = 10_000_000;
        Random random = new Random();

        long start = System.nanoTime();

        for (int i = 0; i < runs; i++) {
            int target = random.nextInt(1_000_000);
            BinarySearcher.search(list, target, comparator);
        }

        long end = System.nanoTime();

        // 4. Results
        long totalNs = end - start;
        double avgNs = totalNs / (double) runs;

        IO.println("Total time (ms): " + totalNs / 1_000_000.0);
        IO.println("Avg per search (ns): " + avgNs);
    }

}
