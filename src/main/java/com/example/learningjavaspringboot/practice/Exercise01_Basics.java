package com.example.learningjavaspringboot.practice;

/**
 * EXERCISE 01 — Warm-up: variables, methods, control flow, arrays, loops.
 *
 * HOW TO RUN:
 *   In your IDE, right-click this file and choose "Run 'Exercise01_Basics.main()'".
 *   (It's a plain Java class with a main method — it does NOT start Spring.)
 *
 * YOUR TASKS:
 *   1. Implement toLetterGrade(int score) below.
 *   2. Implement the loop inside main() to print each score and its letter grade.
 *
 * Leave the parts marked // TODO for yourself. Run it, then tell me you're done
 * and I'll review what you wrote.
 */
public class Exercise01_Basics {

    /**
     * Convert a numeric score (0–100) into a letter grade.
     *   90 and above -> 'A'
     *   80 to 89     -> 'B'
     *   70 to 79     -> 'C'
     *   60 to 69     -> 'D'
     *   below 60     -> 'F'
     *
     * @param score the numeric score
     * @return the letter grade as a char
     */
    public static char toLetterGrade(int score) {
        // TODO: use if / else if / else (or a switch) to return the right char.
        // Replace the line below with your logic.
        if(score <60) return 'F';

        if( score<=69) return 'D';

        if(score <=79) return 'C';

        if(score <=89) return 'B';

        return 'A';
    }

    public static void main(String[] args) {
        // An array of sample scores to classify.
        int[] scores = { 95, 82, 71, 64, 50, 88 };

        System.out.println("Score -> Grade");
        System.out.println("--------------");

        // TODO: loop over every score in the `scores` array.
        //   For each one, call toLetterGrade(...) and print a line like:
        //     95 -> A
        //   Hint: a "for-each" loop reads nicely here:
        //     for (int score : scores) { ... }
        //   Use System.out.println(...) and String concatenation with +,
        //   or System.out.printf("%d -> %c%n", score, grade);
        for(int score : scores){
            System.out.println("From Score "+score+"to letter: "+toLetterGrade(score));
        }

    }
}
