package com.performancelab.experiment;

import java.math.BigDecimal;
import java.util.HashSet;

import com.performancelab.model.Product;

public class ProductEqualityExperiment {
    
    public static void run() {

        Product p1 = new Product(
            1, "Laptop", "Electronics",
            BigDecimal.valueOf(500), 10
        );

        Product p2 = new Product(
            1, "Laptop", "Electronics",
            BigDecimal.valueOf(500), 10
        );

        HashSet<Product> products = new HashSet<>();

        products.add(p1);
        products.add(p2);

        System.out.println(p1 == p2);
        System.out.println(p1.equals(p2));

        System.out.println("Size: " + products.size());
        System.out.println("Hash 1: " + p1.hashCode());
        System.out.println("Hash 2: " + p2.hashCode());
    }
}
