/**
 *  Java program to create, read, update, and delete TreeSet.
 */

package com.mycollections;

import java.util.Set;
import java.util.TreeSet;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        Set<Double> numbers = new TreeSet<>();

        // Add.
        numbers.add(6.8);
        numbers.add(2.9);
        numbers.add(1.2);
        numbers.add(3.4);
        numbers.add(5.6);
        numbers.add(7.4);

        // Display.
        System.out.println(numbers); // Output: [1.2, 2.9, 3.4, 5.6, 6.8, 7.4]

        // Update.
        numbers.add(4.5);
        numbers.add(3.8);

        // Display.
        System.out.println(numbers); // Output: [1.2, 2.9, 3.4, 3.8, 4.5, 5.6, 6.8, 7.4]

        // Clear.
        numbers.clear();

    }
}