package com.performancelab.benchmark;

import java.util.ArrayList;
import com.performancelab.generator.ProductGenerator;
import com.performancelab.model.Product;

public class ArrayListBenchmark {
    
    public static void benchmarkGeneration(int count) {

        long startTime = System.nanoTime();

        ArrayList<Product> products = ProductGenerator.generate(count);

        long endTime = System.nanoTime();

        long duration = endTime - startTime;

        System.out.println("Products \t Duration (ns) \t Duration (ms)");
        System.out.println(
            products.size() + " \t \t " + 
            duration + " \t \t " + 
            (double) duration / 1_000_000
        );
    }

    public static void benchmarkSearch(
        ArrayList<Product> products, int id) {

        int repetitions = 1000;
        int found = 0;

        long startTime = System.nanoTime();

        for (int i = 0; i < repetitions; i++) {
            Product product = findById(products, id);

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

    public static Product findById(
        ArrayList<Product> products, int id) {

        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }

        return null;
    }

    public static void benchmarkGetByIndex(
        ArrayList<Product> products, int index) {

        int repetitions = 1000;
        long checksum = 0;

        long startTime = System.nanoTime();

        for (int i = 0; i < repetitions; i++) {
            Product product = products.get(index);
            checksum += product.getId();
        }

        long endTime = System.nanoTime();

        double average =
                (double) (endTime - startTime) / repetitions;

        System.out.printf(
            "%-12d %-12d %-15d %-15.2f%n",
            products.size(), index, checksum, average
        );
    }
}
