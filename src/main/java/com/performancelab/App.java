package com.performancelab;

import com.performancelab.experiment.ArrayListExperiment;
import com.performancelab.experiment.HashMapExperiment;
import com.performancelab.experiment.IterationExperiment;
import com.performancelab.experiment.MembershipExperiment;
import com.performancelab.experiment.ProductEqualityExperiment;

public class App {
    public static void main(String[] args) {

        if (args.length == 0) {
            showAvailableExperiments();
            return;
        }
        
        switch (args[0]) {

            case "arraylist" ->
                ArrayListExperiment.run();

            case "arraylist-generation" ->
                ArrayListExperiment.runGeneration();

            case "arraylist-search" ->
                ArrayListExperiment.runSearch();

            case "arraylist-index" ->
                ArrayListExperiment.runIndexRetrieval();

            case "hashmap" ->
                HashMapExperiment.run();

            case "iteration" ->
                IterationExperiment.run();

            case "membership" ->
                MembershipExperiment.run();

            case "equality" ->
                ProductEqualityExperiment.run();

            default -> System.out.println(
                "Unknown experiment: " + args[0]
            );
        }
    }

    private static void showAvailableExperiments() {

        System.out.println("Available experiments:");
        System.out.println("  arraylist");
        System.out.println("  arraylist-generation");
        System.out.println("  arraylist-search");
        System.out.println("  arraylist-index");
        System.out.println("  hashmap");
        System.out.println("  iteration");
        System.out.println("  membership");
        System.out.println("  equality");
    }
}
