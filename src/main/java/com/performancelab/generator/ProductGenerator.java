package com.performancelab.generator;

import java.math.BigDecimal;
import java.util.ArrayList;

import com.performancelab.model.Product;

public class ProductGenerator {
    public static ArrayList<Product> generate(int count) {
        ArrayList<Product> products = new ArrayList<>(count);

        for (int i = 1; i <= count; i++) {
            products.add(new Product(
                i, 
                "Product" + i, 
                "Category" + i, 
                new BigDecimal(i * 10.0), 
                i * 5
            ));
        }
        return products;
    }
}
