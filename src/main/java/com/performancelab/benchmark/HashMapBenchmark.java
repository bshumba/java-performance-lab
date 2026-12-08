package com.performancelab.benchmark;

import java.util.HashMap;

import com.performancelab.model.Product;

public class HashMapBenchmark {
    public static void benchmarkSearch(
        HashMap<Integer, Product> products, int id
    ) {
        
        int repetitions = 1000;
        int found = 0;

        long startTime = System.nanoTime();

        for (int i = 0; i < repetitions; i++) {
            Product product = products.get(id);

            if (product != null) {
                found++;
            }
        }

        long endTime = System.nanoTime();

        long duration = endTime - startTime;
        double average = (double) duration / repetitions;

        System.out.printf(
            "%-12d %-12d %-12d %-15.2f%n",
            products.size(), id, found, average
        );
    }
}
