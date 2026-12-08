package com.performancelab.experiment;

import java.util.ArrayList;

import com.performancelab.benchmark.ArrayListBenchmark;
import com.performancelab.generator.ProductGenerator;
import com.performancelab.model.Product;

public class ArrayListExperiment {
    
    private static final int[] SIZES = {
        500, 5000, 10000, 100000
    };

    public static void run() {

        runGeneration();
        runSearch();
        runIndexRetrieval();
    }

    public static void runGeneration() {

        System.out.println("Warming up JVM...");

        int generated = 0;

        for (int i = 0; i < 10; i++) {
            generated += ProductGenerator.generate(10000).size();
        }

        System.out.println("Warmup completed: " + generated);

        System.out.println("\n===== GENERATION BENCHMARK =====");

        for (int i = 1; i <= 5; i++) {

            System.out.println("\nRound " + i);

            for (int size : SIZES) {
                ArrayListBenchmark.benchmarkGeneration(size);
            }
        }
    }

    public static void runSearch() {

        ArrayList<Product> warmupProducts =
                ProductGenerator.generate(10000);

        System.out.println("\nWarming up JVM...");

        for (int i = 0; i < 10; i++) {

            ArrayListBenchmark.benchmarkSearch(
                    warmupProducts, 10000);

            ArrayListBenchmark.benchmarkSearch(
                    warmupProducts, 10001);
        }

        System.out.println("\n===== SEARCH BENCHMARK =====");

        System.out.printf(
            "%-12s %-12s %-12s %-15s%n",
            "Products", "Search ID", "Found", "Avg (ns)"
        );

        for (int size : SIZES) {

            ArrayList<Product> products =
                    ProductGenerator.generate(size);

            ArrayListBenchmark.benchmarkSearch(products, 1);

            ArrayListBenchmark.benchmarkSearch(products, size / 2);

            ArrayListBenchmark.benchmarkSearch(products, size);

            ArrayListBenchmark.benchmarkSearch(products, size + 1);

            System.out.println();
        }
    }

    public static void runIndexRetrieval() {

        ArrayList<Product> warmupProducts =
                ProductGenerator.generate(10000);

        System.out.println("\nWarming up JVM...");

        for (int i = 0; i < 10; i++) {

            ArrayListBenchmark.benchmarkGetByIndex(
                    warmupProducts, 9999);
        }

        System.out.println("\n===== INDEX BENCHMARK =====");

        System.out.printf(
            "%-12s %-12s %-15s %-15s%n",
            "Products", "Index", "Checksum", "Avg (ns)"
        );

        for (int size : SIZES) {

            ArrayList<Product> products =
                    ProductGenerator.generate(size);

            ArrayListBenchmark.benchmarkGetByIndex(
                    products, 0);

            ArrayListBenchmark.benchmarkGetByIndex(
                    products, size / 2);

            ArrayListBenchmark.benchmarkGetByIndex(
                    products, size - 1);

            System.out.println();
        }
    }
}
