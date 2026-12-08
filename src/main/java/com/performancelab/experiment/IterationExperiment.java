package com.performancelab.experiment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import com.performancelab.benchmark.IterationBenchmark;
import com.performancelab.generator.ProductGenerator;
import com.performancelab.model.Product;

public class IterationExperiment {
    
    public static void run() {

        int[] sizes = {500, 5000, 10000, 100000};

        System.out.println("Warming up JVM...");

        for (int i = 0; i < 10; i++) {
            runBenchmark(10000);
        }

        System.out.println("\n===== ITERATION BENCHMARK =====");

        System.out.printf(
            "%-15s %-12s %-20s %-15s %-15s%n",
            "Collection",
            "Products",
            "Total Quantity",
            "Avg (ns)",
            "Avg (ms)"
        );

        for (int size : sizes) {
            runBenchmark(size);
            System.out.println();
        }
    }

    private static void runBenchmark(int count) {

        ArrayList<Product> list =
                ProductGenerator.generate(count);

        HashSet<Product> set = new HashSet<>(list);

        HashMap<Integer, Product> map = new HashMap<>();

        for (Product product : list) {
            map.put(product.getId(), product);
        }

        IterationBenchmark.benchmarkIteration(
                "ArrayList", list);

        IterationBenchmark.benchmarkIteration(
                "HashSet", set);

        IterationBenchmark.benchmarkIteration(
                "HashMap", map.values());
    }
}
