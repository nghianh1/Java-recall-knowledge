package com.example.learningjavaspringboot.practice;

import java.util.ArrayList;
import java.util.List;

/**
 * EXERCISE 04 — Interfaces & Polymorphism (with a little inheritance).
 *
 * HOW TO RUN:
 *   In your IDE, right-click this file and choose "Run 'Exercise04_Interfaces.main()'".
 *   (Plain Java with a main method — it does NOT start Spring.)
 *
 * THE BIG IDEA — PROGRAM TO AN INTERFACE, NOT A CONCRETE CLASS:
 *   An INTERFACE is a CONTRACT: a list of methods a type promises to provide,
 *   with no code behind them. Here:
 *
 *       interface Shape { double area(); double perimeter(); }
 *
 *   says "anything calling itself a Shape MUST be able to report its area and
 *   perimeter." A Circle, a Rectangle, a Square each fulfill that contract in
 *   their OWN way (`implements Shape` + `@Override`).
 *
 *   POLYMORPHISM ("many forms") is the payoff: once they all share the Shape
 *   contract, code can hold a `Shape` and call `area()` WITHOUT knowing or
 *   caring which concrete shape it really is. You can add a Triangle next week
 *   and the totalling code below never changes. That's the whole game.
 *
 *   You'll also meet two more tools:
 *     - DEFAULT METHODS (Java 8+): an interface CAN ship a ready-made method
 *       body with `default`. See describe() — every Shape gets it for free.
 *     - INHERITANCE: `class Square extends Rectangle` reuses a parent class.
 *       A square IS-A rectangle whose width equals its height.
 *
 * YOUR TASKS (each marked // TODO below):
 *   1. Circle is WORKED FOR YOU as a model — read it carefully.
 *   2. Implement Rectangle  (fields, validating constructor, area, perimeter).
 *   3. Implement Square     by EXTENDING Rectangle (one line in the constructor).
 *   4. Fill in the TODOs inside main() to build a List<Shape> and total it up.
 *   5. Answer the "think" question in a comment.
 *
 * Run it, then tell me you're done and I'll review what you wrote.
 */
public class Exercise04_Interfaces {

    public static void main(String[] args) {
        // --- WORKED for you: a Circle, held in a variable typed as `Shape` ---
        // Notice the LEFT side says Shape, not Circle. We're already treating it
        // through the contract, not the concrete type. That's polymorphism.
        Shape circle = new Circle(2.0);
        System.out.println(circle.describe());   // describe() is the default method

        // TODO 4a: create a Rectangle(3.0, 4.0) and a Square(5.0).
        Shape rectange = new Rectangle(3.0,4.0);
        Shape square = new Square(5.0);
        // TODO 4b: put all THREE shapes (circle, rectangle, square) into a
        //          List<Shape> named `shapes`. The element type is Shape — that
        //          is what lets one list hold three different concrete classes.
        List<Shape> shapes = new ArrayList<>();
        shapes.add(circle);
        shapes.add(rectange);
        shapes.add(square);
        // TODO 4c: loop over `shapes` with a for-each loop and print each one's
        //          describe(). You should see all three lines without any
        //          if/else on the type — each shape describes ITSELF correctly.
        shapes.forEach(shape -> System.out.println(shape.describe()));
        // TODO 4d: compute the TOTAL area of every shape in `shapes` (add them
        //          up in a double accumulator) and print:  "Total area: <sum>".
        double totalArea = shapes.stream().mapToDouble(Shape::area).sum();
        System.out.println("Total area: <"+totalArea+">.");
        // TODO 5 (think, no code needed): the loop above calls shape.area() and
        //   the RIGHT version runs for each shape, even though the list only
        //   knows them as `Shape`. How does Java know to run Circle.area() for
        //   the circle and Rectangle.area() for the rectangle? And why is
        //   List<Shape> better here than three separate typed variables? Jot
        //   your answer in a comment.

    }
}

/**
 * The CONTRACT. No fields, no constructors — just the methods every shape must
 * provide, plus one default method they all inherit ready-made.
 */
interface Shape {

    double area();        // abstract: no body — implementers MUST supply one

    double perimeter();   // abstract: same

    /**
     * A DEFAULT method: the interface provides the body, so every Shape gets
     * this for free and none of them have to write it. It calls area() and
     * perimeter() — which resolve to whichever concrete shape is running.
     *
     * getClass().getSimpleName() returns the real runtime type's name
     * ("Circle", "Rectangle", "Square") — handy proof of polymorphism.
     */
    default String describe() {
        return getClass().getSimpleName()
                + "[area=" + area() + ", perimeter=" + perimeter() + "]";
    }
}

/**
 * WORKED EXAMPLE — copy this shape's structure for Rectangle.
 *   - private final field (encapsulation, from Ex02)
 *   - validating constructor (guard BEFORE assigning)
 *   - @Override on each contract method so the compiler checks you really are
 *     implementing something from Shape (catches typos like `aera()`).
 */
class Circle implements Shape {

    private final double radius;

    public Circle(double radius) {
        if (radius <= 0) throw new IllegalArgumentException("radius must be positive");
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;   // circumference
    }
}

/**
 * TODO 2 — implement Rectangle so it fulfills the Shape contract.
 *
 * Steps (mirror Circle):
 *   1. Two private final fields: width and height.
 *   2. A constructor Rectangle(double width, double height) that:
 *        - rejects width <= 0 or height <= 0 with IllegalArgumentException,
 *        - then assigns this.width / this.height.
 *   3. @Override area()       -> width * height
 *   4. @Override perimeter()  -> 2 * (width + height)
 *
 * (The two methods are stubbed to return 0 just so the file compiles right now.
 *  Replace the stubs — and add the fields + constructor above them.)
 */
class Rectangle implements Shape {
    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        if(width<=0 || height<=0) throw new IllegalArgumentException("width and height must be greater than 0");

        this.width = width;
        this.height = height;
    }

    // TODO 2: add `private final double width;` and `height;` here,
    //         plus the validating constructor described above.

    @Override
    public double area() {
        return width*height; // <-- replace with width * height
    }

    @Override
    public double perimeter() {
        return 2*(width+height); // <-- replace with 2 * (width + height)
    }
}

/**
 * TODO 3 — implement Square by EXTENDING Rectangle.
 *
 * A square is just a rectangle whose width and height are equal, so it can
 * REUSE all of Rectangle's logic — you don't rewrite area() or perimeter().
 *
 * Your only job: in the constructor, forward the single `side` to Rectangle's
 * constructor as BOTH the width and the height, using super(...).
 *   - `super(...)` calls the parent (Rectangle) constructor.
 *   - It must be the FIRST statement in the constructor.
 *
 * Once you pass `side` for both, Square inherits area(), perimeter(), AND the
 * describe() default method automatically — nothing else to write.
 */
class Square extends Rectangle {

    public Square(double side) {
        super(side, side); // TODO 3: pass `side` for BOTH width and height instead of 0, 0
    }
}
