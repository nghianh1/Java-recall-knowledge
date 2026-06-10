package com.example.learningjavaspringboot.practice;

// We import the SPECIFIC types we use (not java.util.*) so a reader can see
// at a glance which collections this file depends on. This is the common
// style in production code.
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * EXERCISE 03 — Collections: List, Set, Map.
 *
 * HOW TO RUN:
 *   In your IDE, right-click this file and choose "Run 'Exercise03_Collections.main()'".
 *   (Plain Java with a main method — it does NOT start Spring.)
 *
 * THE BIG IDEA — PICK THE RIGHT CONTAINER:
 *   An ARRAY (Exercise 01) has a fixed size and only an index. Collections are
 *   flexible containers, and each kind answers a different question:
 *
 *     List<E>      an ORDERED sequence that ALLOWS DUPLICATES.
 *                  "What was ordered, in order?"  -> ArrayList
 *     Set<E>       a bag of UNIQUE elements, NO duplicates, order not guaranteed.
 *                  "Which DISTINCT fruits appeared?"  -> HashSet
 *     Map<K,V>     a lookup table of KEY -> VALUE pairs, keys are unique.
 *                  "How many times was EACH fruit ordered?"  -> HashMap
 *
 *   Notice the angle brackets: List<String>, Map<String, Integer>. Those are
 *   GENERICS — they tell the compiler what's inside, so you get type checking
 *   and no casting. A Map<String, Integer> can ONLY hold String keys and
 *   Integer values.
 *
 * YOUR TASKS (each marked // TODO below):
 *   1. distinctItems(...)  is WORKED FOR YOU as a model — read it carefully.
 *   2. countByItem(...)    build a Map of item -> how many times it appears.
 *   3. mostOrdered(...)    walk the Map and return the key with the highest count.
 *   4. Fill in the TODOs inside main() to call your methods and print results.
 *   5. Answer the "think" question at the bottom of main() in a comment.
 *
 * Run it, then tell me you're done and I'll review what you wrote.
 */
public class Exercise03_Collections {

    public static void main(String[] args) {
        // A day's fruit orders. Note the DUPLICATES on purpose — that's what
        // makes the Set and Map interesting.
        List<String> orders = List.of(
                "apple", "banana", "apple", "cherry", "banana", "apple");

        System.out.println("All orders (a List, duplicates kept): " + orders);

        // --- WORKED for you ---
        Set<String> distinct = distinctItems(orders);
        System.out.println("Distinct fruits (a Set): " + distinct);

        // TODO 4a: call countByItem(orders), store it in a Map<String, Integer>
        //          named `counts`, then print it. Expected:
        //          {banana=2, cherry=1, apple=3}  (order may vary — it's a HashMap)
        Map<String, Integer> counts = countByItem(orders); // <-- replace
        System.out.println(counts);
        // TODO 4b: call mostOrdered(counts) and print a line like:
        //          "Most ordered: apple (3)"
        //          Hint: you'll need both the returned key AND counts.get(key).
        System.out.println("Most ordered: "+mostOrdered(counts) +" ("+counts.get(mostOrdered(counts))+")");
        // TODO 5 (think, no code needed): we printed `distinct` and the order of
        //   fruits was NOT the same order they were added. Why does a HashSet
        //   not preserve insertion order — and which Set/Map would you reach for
        //   if you DID need predictable order? Jot your answer in a comment here.
        // HashSet stores elements based on their hash values, not insertion order.
        // Therefore the iteration order is not guaranteed and may appear random.
        //
        // If insertion order must be preserved, use LinkedHashSet.
        // For maps, use LinkedHashMap.
        //
        // If elements should be automatically sorted, use TreeSet / TreeMap.

    }

    /**
     * WORKED EXAMPLE — return the set of DISTINCT items.
     *
     * A HashSet's constructor accepts any collection and drops duplicates for
     * you: every element is added, but a Set silently ignores a value it already
     * holds. So six orders with repeats collapse to three unique fruits.
     */
    static Set<String> distinctItems(List<String> items) {
        return new HashSet<>(items);
    }

    /**
     * TODO 2 — count how many times each item appears.
     *
     * Return a Map where each KEY is a fruit and its VALUE is the count.
     * For the sample data that's {apple=3, banana=2, cherry=1}.
     *
     * Pattern to use (a "frequency map"):
     *   1. Create an empty result:  Map<String, Integer> counts = new HashMap<>();
     *   2. Loop over `items` with a for-each loop.
     *   3. For each item, set its count to (current count) + 1.
     *      The clean way: counts.put(item, counts.getOrDefault(item, 0) + 1);
     *      getOrDefault(key, 0) returns the stored count, or 0 if the key is new
     *      — so you don't have to special-case "first time I've seen this fruit".
     *   4. return counts;
     */
    static Map<String, Integer> countByItem(List<String> items) {
        // TODO 2: replace the stub below with the frequency-map logic above.
        Map<String, Integer> counts = new HashMap<>();

        for(String item: items){
            counts.put(item,counts.getOrDefault(item,0)+1);
        }

        return counts; // <-- replace
    }


    /**
     * TODO 3 — return the KEY with the highest value in the map.
     *
     * For {apple=3, banana=2, cherry=1} this returns "apple".
     *
     * Pattern (find-the-max while looping):
     *   - Track the best key seen so far and its count (start them as null / -1).
     *   - Loop over the map's entries:  for (Map.Entry<String, Integer> e : counts.entrySet())
     *       e.getKey() is the fruit, e.getValue() is its count.
     *   - Whenever you see a count greater than the best so far, remember this key.
     *   - After the loop, return the best key.
     *   (Don't worry about ties for now — returning any one of the top items is fine.)
     */
    static String mostOrdered(Map<String, Integer> counts) {
        // TODO 3: replace the stub below.
        String bestKey = null;
        int bestCount = -1;

        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            if (e.getValue() > bestCount) {
                bestCount = e.getValue();
                bestKey = e.getKey();
            }
        }

        return bestKey;
    }
}
