package com.example.learningjavaspringboot.practice;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * EXERCISE 05 — The Streams API: filter, map, collect, reduce, Optional.
 *
 * HOW TO RUN:
 *   In your IDE, right-click this file and choose "Run 'Exercise05_Streams.main()'".
 *   (Plain Java with a main method — it does NOT start Spring.)
 *
 * THE BIG IDEA — DESCRIBE *WHAT*, NOT *HOW*:
 *   In Ex03 you counted fruit with a manual loop: create a map, walk the list,
 *   mutate the map. A STREAM lets you instead DESCRIBE the result as a pipeline
 *   of steps, and the JVM does the looping:
 *
 *       list.stream()                 // 1. SOURCE      — start a pipeline
 *           .filter(p -> p.inStock()) // 2. INTERMEDIATE — keep some elements
 *           .map(Product::name)       // 3. INTERMEDIATE — transform each one
 *           .sorted()                 // 3. INTERMEDIATE — reorder
 *           .toList();                // 4. TERMINAL     — produce a result
 *
 *   Two rules that explain almost everything about streams:
 *     - INTERMEDIATE ops (filter, map, sorted, distinct...) are LAZY: they just
 *       record what to do and return another stream. Nothing actually runs yet.
 *     - A TERMINAL op (toList, collect, sum, count, max, forEach...) triggers the
 *       whole pipeline ONCE and produces a value. After it runs, the stream is
 *       USED UP — you can't reuse it.
 *
 *   A LAMBDA  `p -> p.inStock()`  is an inline function. A METHOD REFERENCE
 *   `Product::name` is shorthand for the lambda `p -> p.name()`. Use whichever
 *   reads better.
 *
 * ABOUT THE DATA — `record`:
 *   `Product` below is a RECORD (Java 16+): a compact, immutable data carrier.
 *   One line gives you the fields, a constructor, getters (called name(),
 *   price(), ...), equals/hashCode, and toString — no boilerplate.
 *
 * YOUR TASKS (each marked // TODO below):
 *   1. productNames(...) is WORKED FOR YOU as a model — read it carefully.
 *   2. inStockNamesUnder(...)  filter + map + sorted + collect to a List.
 *   3. averagePrice(...)       reduce a stream of prices to one number (Optional!).
 *   4. countByCategory(...)    the Ex03 frequency map — but the Stream way.
 *   5. mostExpensive(...)      find the max; results come back as an Optional.
 *   6. Fill in the TODOs in main() to call them, then answer the think question.
 *
 * Run it, then tell me you're done and I'll review what you wrote.
 */
public class Exercise05_Streams {

    /**
     * A product in a tiny catalog. As a record, `new Product("Pen","stationery",1.5,true)`
     * just works, and p.name() / p.price() read the fields.
     */
    record Product(String name, String category, double price, boolean inStock) {}

    public static void main(String[] args) {
        List<Product> catalog = List.of(
                new Product("Notebook",  "stationery", 4.50, true),
                new Product("Pen",       "stationery", 1.20, true),
                new Product("Backpack",  "bags",      39.90, false),
                new Product("Water Bottle","kitchen",  12.00, true),
                new Product("Stapler",   "stationery", 8.75, false),
                new Product("Lunch Box", "kitchen",    9.50, true));

        // --- WORKED for you: every product name, transformed and collected ---
        System.out.println("All names: " + productNames(catalog));

        // TODO 6a: print inStockNamesUnder(catalog, 10.0).
        //          Expected (sorted): [Lunch Box, Notebook, Pen]

        // TODO 6b: print averagePrice(catalog) of the IN-STOCK products.

        // TODO 6c: print countByCategory(catalog).
        //          Expected: {stationery=3, bags=1, kitchen=2}  (order may vary)

        // TODO 6d: mostExpensive(catalog) returns an Optional<Product>. Print the
        //          name if present, or "none" if the catalog were empty. Hint:
        //              mostExpensive(catalog).map(Product::name).orElse("none")

        // TODO 7 (think, no code needed): in productNames() the pipeline ends
        //   with .toList(). What happens if you DELETE that terminal call — does
        //   filter/map still run? And why can't you store the stream in a
        //   variable and call .toList() on it twice? Jot your answer in a comment.
    }

    /**
     * WORKED EXAMPLE — turn the catalog into a list of just the names.
     *   stream()  -> map(each product to its name)  -> collect into a List.
     * `Product::name` is a method reference; it means `p -> p.name()`.
     */
    static List<String> productNames(List<Product> products) {
        return products.stream()
                .map(Product::name)
                .toList();
    }

    /**
     * TODO 2 — names of products that are IN STOCK and cost LESS THAN maxPrice,
     * sorted alphabetically, as a List<String>.
     *
     * Pipeline to build:
     *   products.stream()
     *       .filter(p -> p.inStock())              // keep in-stock only
     *       .filter(p -> p.price() < maxPrice)     // keep cheap ones (can combine with &&)
     *       .map(Product::name)                    // Product -> String
     *       .sorted()                              // alphabetical
     *       .toList();                             // terminal: collect to List
     */
    static List<String> inStockNamesUnder(List<Product> products, double maxPrice) {
        // TODO 2: replace the stub below with the pipeline above.
        return List.of(); // <-- replace
    }

    /**
     * TODO 3 — the AVERAGE price of the IN-STOCK products.
     *
     * When you turn a stream into numbers you get a specialized stream with math
     * built in:
     *   products.stream()
     *       .filter(Product::inStock)
     *       .mapToDouble(Product::price)   // -> a DoubleStream
     *       .average();                    // -> OptionalDouble (empty if no items!)
     *
     * average() returns an OptionalDouble because "the average of nothing" has no
     * answer. Unwrap it with .orElse(0.0) to return a plain double.
     */
    static double averagePrice(List<Product> products) {
        // TODO 3: replace the stub below.
        return 0; // <-- replace
    }

    /**
     * TODO 4 — count how many products are in each category.
     *   Expected: {stationery=3, bags=1, kitchen=2}
     *
     * This is the SAME result as your Ex03 frequency map, but instead of a manual
     * loop you describe it with a "downstream collector":
     *   products.stream()
     *       .collect(Collectors.groupingBy(
     *               Product::category,        // the KEY: group by this
     *               Collectors.counting()));  // the VALUE: how many in each group
     *
     * (groupingBy returns Map<String, Long> — counting() produces Long.)
     */
    static Map<String, Long> countByCategory(List<Product> products) {
        // TODO 4: replace the stub below.
        return Map.of(); // <-- replace
    }

    /**
     * TODO 5 — the single most expensive product.
     *
     * max() needs to know HOW to compare two products, so you hand it a
     * Comparator. There's a ready-made builder for "compare by a number field":
     *   products.stream()
     *       .max(Comparator.comparingDouble(Product::price));
     *
     * It returns Optional<Product> — empty if the list was empty — so the caller
     * is forced to handle "there is no max". (You'll need to import
     * java.util.Comparator, or write the fully-qualified name.)
     */
    static Optional<Product> mostExpensive(List<Product> products) {
        // TODO 5: replace the stub below.
        return Optional.empty(); // <-- replace
    }
}
