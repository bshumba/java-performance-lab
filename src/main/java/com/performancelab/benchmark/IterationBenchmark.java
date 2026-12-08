package com.performancelab.benchmark;

import java.util.Collection;

import com.performancelab.model.Product;

public class IterationBenchmark {
    
    public static void benchmarkIteration(
            String collectionName,
            Collection<Product> products) {

        int repetitions = 100;
        long totalQuantity = 0;

        long startTime = System.nanoTime();

        for (int i = 0; i < repetitions; i++) {

            for (Product product : products) {
                totalQuantity += product.getQuantity();
            }
        }

        long endTime = System.nanoTime();

        long duration = endTime - startTime;

        double averageNs =
                (double) duration / repetitions;

        double averageMs = averageNs / 1_000_000.0;

        System.out.printf(
            "%-15s %-12d %-15d %-15.2f %-15.6f%n",
            collectionName,
            products.size(),
            totalQuantity,
            averageNs,
            averageMs
        );
    }
}
