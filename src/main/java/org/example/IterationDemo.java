package org.example;

import java.util.ArrayList;
import java.util.Iterator;

public class IterationDemo {
    public static void main(String[] args) {

        // Create an ArrayList of names
        ArrayList<String> names = new ArrayList<>();

        // Add elements
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("Diana");

        System.out.println("=== Iterating Using Different Methods ===\n");

        // ---------- 1. Using for loop (index-based) ----------
        System.out.println("1. Using for loop:");
        for (int i = 0; i < names.size(); i++) {
            System.out.println("Index " + i + ": " + names.get(i));
        }

        System.out.println(); // line break

        // ---------- 2. Using enhanced for-each loop ----------
        System.out.println("2. Using for-each loop:");
        for (String name : names) {
            System.out.println("Name: " + name);
        }

        System.out.println(); // line break

        // ---------- 3. Using Iterator ----------
        System.out.println("3. Using Iterator:");
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            String name = iterator.next();
            System.out.println("Name: " + name);
        }

        // ---------- Extra: Removing while iterating safely ----------
        System.out.println("\nRemoving names starting with 'D' using Iterator:");
        iterator = names.iterator(); // get new iterator

        while (iterator.hasNext()) {
            String name = iterator.next();
            if (name.startsWith("D")) {
                iterator.remove(); // safe removal during iteration
            }
        }

        System.out.println("Updated List: " + names);
    }
}
