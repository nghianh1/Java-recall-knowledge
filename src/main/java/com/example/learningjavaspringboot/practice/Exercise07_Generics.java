package com.example.learningjavaspringboot.practice;

import java.util.List;

/**
 * EXERCISE 07 — Generics: type parameters, generic methods, bounds, wildcards.
 *
 * HOW TO RUN:
 *   In your IDE, right-click this file and choose "Run 'Exercise07_Generics.main()'".
 *   (Plain Java with a main method — it does NOT start Spring.)
 *
 * THE BIG IDEA — WRITE IT ONCE, FOR ANY TYPE, WITH NO CASTS:
 *   Generics let a class or method be PARAMETERIZED by a type, the same way a
 *   method is parameterized by a value. `List<String>` is "the List code, but
 *   specialized to String." The compiler then guarantees you can only put Strings
 *   in and you get Strings out — no casting, and mistakes are caught at COMPILE
 *   time instead of blowing up as a ClassCastException at runtime.
 *
 *   The pieces, by example:
 *
 *     class Box<T> { ... }                 // GENERIC CLASS: T is a placeholder type,
 *                                          //   chosen when you write new Box<String>()
 *
 *     <T> T firstOf(List<T> items)         // GENERIC METHOD: the <T> before the
 *                                          //   return type declares the type variable
 *
 *     <T extends Comparable<T>> T maxOf(..)// BOUNDED: T can be anything, AS LONG AS
 *                                          //   it implements Comparable (so we may
 *                                          //   call compareTo on it)
 *
 *     double sum(List<? extends Number> n) // WILDCARD: accepts List<Integer>,
 *                                          //   List<Double>, ... not just List<Number>
 *
 *   Why the wildcard is needed: generics are INVARIANT. A List<Integer> is NOT a
 *   List<Number>, even though an Integer IS a Number. `? extends Number` is how you
 *   say "a list of Number or any subtype." Rule of thumb — PECS: if a parameter is
 *   a PRODUCER you read from, use `? extends`; if it's a CONSUMER you write into,
 *   use `? super`.
 *
 * YOUR TASKS (each marked // TODO below):
 *   1. Pair<A, B>   build a generic class holding two values of different types.
 *   2. firstOf(...)  a simple GENERIC METHOD over any list.
 *   3. maxOf(...)    a BOUNDED generic method (T must be Comparable).
 *   4. sum(...)      a WILDCARD parameter (List<? extends Number>).
 *   5. Answer the "think" question in a comment.
 *
 * Box<T> is WORKED FOR YOU as the model for a generic class — read it first.
 * Run it, then tell me you're done and I'll review what you wrote.
 */
public class Exercise07_Generics {

    public static void main(String[] args) {
        // ===== WORKED MODEL: a generic class in action =====
        // Note: NO casts anywhere. The compiler knows greeting holds a String and
        // number holds an Integer, purely from the <...> you wrote at creation.
        Box<String> greeting = new Box<>("hello");
        System.out.println(greeting.get().toUpperCase());   // String method, no cast

        Box<Integer> number = new Box<>(42);
        System.out.println(number.get() + 1);               // Integer arithmetic, no cast
        System.out.println("Box says: " + greeting + ", empty? " + new Box<>(null).isEmpty());
        System.out.println();

        // ===== YOUR TURN — these call your TODO methods (stubbed for now) =====

        // TODO 2 uses firstOf on lists of DIFFERENT types — one method, any T:
        System.out.println("firstOf words: " + firstOf(List.of("apple", "banana", "cherry")));
        System.out.println("firstOf ints:  " + firstOf(List.of(10, 20, 30)));

        // TODO 3 uses maxOf — works for anything Comparable (Integer AND String):
        System.out.println("maxOf ints:  " + maxOf(List.of(3, 7, 2, 9, 4)));     // -> 9
        System.out.println("maxOf words: " + maxOf(List.of("pear", "apple", "kiwi"))); // -> pear

        // TODO 4 uses sum — the wildcard lets BOTH of these compile:
        System.out.println("sum ints:    " + sum(List.of(1, 2, 3)));      // -> 6.0
        System.out.println("sum doubles: " + sum(List.of(1.5, 2.5)));     // -> 4.0

        // TODO 1e (after you build Pair below): uncomment these three lines.
         Pair<String, Integer> account = new Pair<>("Alice", 100);
         System.out.println(account.getFirst() + " has balance " + account.getSecond());
         System.out.println(account);   // expect: Pair[Alice, 100]

        // TODO 5 (think, no code needed): (a) what does generics buy you over the
        //   old "List of Object + cast" style? (b) sum() takes
        //   List<? extends Number>. Why can't its parameter just be List<Number> —
        //   what would break at the call sites above? Jot your answer here.
    }

    /**
     * TODO 2 — return the FIRST element of any list. Assume the list is non-empty.
     *
     * This is a GENERIC METHOD: the `<T>` right before the return type declares a
     * fresh type variable for this one method. T is inferred from the argument, so
     * firstOf(List.of("a","b")) returns a String and firstOf(List.of(1,2)) an Integer.
     *
     * Implement: return items.get(0);
     */
    static <T> T firstOf(List<T> items) {
        // TODO 2: replace the stub below.
        return items.getFirst(); // <-- replace
    }

    /**
     * TODO 3 — return the largest element of a list.
     *
     * To compare two T's you must be able to call compareTo — but a bare <T> has no
     * such method. The BOUND `<T extends Comparable<T>>` promises "T implements
     * Comparable<T>", which unlocks a.compareTo(b):
     *      a.compareTo(b) <  0   means a is smaller than b
     *      a.compareTo(b) >  0   means a is larger
     *
     * Implement (find-the-max loop, like your Ex03):
     *   - start `max` = items.get(0)
     *   - for each item, if item.compareTo(max) > 0, max = item
     *   - return max
     * (Assume the list is non-empty. Works for Integer, String, Double, ... — any
     *  type that knows how to order itself.)
     */
    static <T extends Comparable<T>> T maxOf(List<T> items) {
        // TODO 3: replace the stub below.
        T max = items.getFirst();
        for (T item : items){
            if(item.compareTo(max)>0){
                max=item;
            }
        }

        return max; // <-- replace
    }

    /**
     * TODO 4 — sum a list of numbers and return the total as a double.
     *
     * The parameter is List<? extends Number> — a list of Number OR ANY SUBTYPE
     * (Integer, Double, Long...). This is why both `sum(List.of(1,2,3))` (a
     * List<Integer>) and `sum(List.of(1.5,2.5))` (a List<Double>) compile. If the
     * parameter were List<Number>, NEITHER call would compile, because List<Integer>
     * is not a List<Number> (generics are invariant).
     *
     * Every Number knows how to give itself as a double via n.doubleValue().
     *
     * Implement:
     *   double total = 0;
     *   for (Number n : numbers) total += n.doubleValue();
     *   return total;
     */
    static double sum(List<? extends Number> numbers) {
        // TODO 4: replace the stub below.
        double total = 0;
        for (Number n : numbers) total += n.doubleValue();
        return total;
    }
}

/**
 * WORKED MODEL — a generic class.
 *
 * `<T>` after the class name is a TYPE PARAMETER: a stand-in for a real type that
 * the caller picks (Box<String>, Box<Integer>, ...). Inside the class you use T
 * just like a normal type — for fields, parameters, and return types.
 */
class Box<T> {

    private final T value;          // a field whose type is the parameter T

    public Box(T value) {           // constructor takes a T
        this.value = value;
    }

    public T get() {                // returns a T — caller gets the exact type back
        return value;
    }

    public boolean isEmpty() {
        return value == null;
    }

    @Override
    public String toString() {
        return "Box[" + value + "]";
    }
}

/**
 * TODO 1 — build Pair, a generic class holding TWO values of (possibly) different
 * types. Mirror Box, but with two type parameters: <A, B>.
 *
 *   1a. Two private final fields: `first` of type A, `second` of type B.
 *   1b. A constructor Pair(A first, B second) that assigns both (use this.first = ...).
 *   1c. Accessors:  public A first()   and   public B second().
 *   1d. A toString() returning e.g.  "Pair[Alice, 100]".
 *
 * The class body is empty so the file still compiles. Add the members above, then
 * uncomment the Pair lines (TODO 1e) in main() to try it:
 *   new Pair<>("Alice", 100)  ->  A is String, B is Integer, inferred from the args.
 */
class Pair<A, B> {
    // TODO 1: implement the fields, constructor, accessors, and toString described above.
    private final A first;
    private final B second;

    public Pair(A first, B second){
        this.first=first;
        this.second=second;
    }

    public A getFirst() {
        return first;
    }

    public B getSecond() {
        return second;
    }

    @Override
    public String toString() {
        return "Pair["+this.first+","+this.second+"].";
    }
}
