package com.performancelab.benchmark;

import java.util.Collection;

import com.performancelab.model.Product;

public class MembershipBenchmark {
    public static void benchmarkContains(
            Collection<Product> products,
            Product target) {

        int repetitions = 1000;
        int found = 0;

        long startTime = System.nanoTime();

        for (int i = 0; i < repetitions; i++) {

            if (products.contains(target)) {
                found++;
            }
        }

        long endTime = System.nanoTime();

        double average =
                (double) (endTime - startTime) / repetitions;

        System.out.printf(
            "%-15s %-12d %-12d %-12d %-15.2f%n",
            products.getClass().getSimpleName(),
            products.size(),
            target.getId(),
            found,
            average
        );
    }
}
