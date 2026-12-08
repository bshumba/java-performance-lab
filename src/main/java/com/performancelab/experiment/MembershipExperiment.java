package com.performancelab.experiment;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;

import com.performancelab.benchmark.MembershipBenchmark;
import com.performancelab.generator.ProductGenerator;
import com.performancelab.model.Product;

public class MembershipExperiment {
    
    public static void run() {

        int[] sizes = {500, 5000, 10000, 100000};

        System.out.println("Warming up JVM...");

        for (int i = 0; i < 10; i++) {
            runBenchmark(10000);
        }

        System.out.println("\n===== MEMBERSHIP BENCHMARK =====");

        System.out.printf(
            "%-15s %-12s %-12s %-12s %-15s%n",
            "Collection", "Products", "Search ID",
            "Found", "Avg (ns)"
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

        int[] searchIds = {
            1, count / 2, count, count + 1
        };

        for (int id : searchIds) {

            Product target = createTarget(id);

            MembershipBenchmark.benchmarkContains(
                    list, target);

            MembershipBenchmark.benchmarkContains(
                    set, target);
        }
    }

    private static Product createTarget(int id) {

        return new Product(
            id,
            "Search Target",
            "Unknown",
            BigDecimal.ZERO,
            0
        );
    }
}
