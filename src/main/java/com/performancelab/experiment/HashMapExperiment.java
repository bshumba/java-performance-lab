package com.performancelab.experiment;

import java.util.ArrayList;
import java.util.HashMap;

import com.performancelab.benchmark.HashMapBenchmark;
import com.performancelab.generator.ProductGenerator;
import com.performancelab.model.Product;

public class HashMapExperiment {
    
    public static void run() {

        int[] sizes = {500, 5000, 10000, 100000};

        HashMap<Integer, Product> warmupProducts =
                generateHashMap(10000);

        System.out.println("Warming up JVM...");

        for (int i = 0; i < 10; i++) {

            HashMapBenchmark.benchmarkSearch(
                    warmupProducts, 10000);

            HashMapBenchmark.benchmarkSearch(
                    warmupProducts, 10001);
        }

        System.out.println("\n===== HASHMAP BENCHMARK =====");

        System.out.printf(
            "%-12s %-12s %-12s %-15s%n",
            "Products", "Search ID", "Found", "Avg (ns)"
        );

        for (int size : sizes) {

            HashMap<Integer, Product> products =
                    generateHashMap(size);

            HashMapBenchmark.benchmarkSearch(products, 1);

            HashMapBenchmark.benchmarkSearch(products, size / 2);

            HashMapBenchmark.benchmarkSearch(products, size);

            HashMapBenchmark.benchmarkSearch(products, size + 1);

            System.out.println();
        }
    }

    private static HashMap<Integer, Product> generateHashMap(
            int count) {

        ArrayList<Product> products =
                ProductGenerator.generate(count);

        HashMap<Integer, Product> map = new HashMap<>();

        for (Product product : products) {
            map.put(product.getId(), product);
        }

        return map;
    }
}
