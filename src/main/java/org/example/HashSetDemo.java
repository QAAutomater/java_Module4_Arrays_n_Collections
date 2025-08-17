package org.example;

import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {

        // ---------- Creating a HashSet ----------
        System.out.println("=== HashSet Example ===");

        // Create a HashSet to store unique student names
        HashSet<String> students = new HashSet<>();

        // ---------- Adding Elements ----------
        students.add("Alice");
        students.add("Bob");
        students.add("Charlie");
        students.add("Diana");

        // Attempt to add duplicate elements
        students.add("Bob");
        students.add("Alice");

        // Print the HashSet
        System.out.println("Student Set: " + students);

        // ---------- Checking if Element Exists ----------
        System.out.println("\nContains 'Charlie'? " + students.contains("Charlie"));
        System.out.println("Contains 'Eve'? " + students.contains("Eve"));

        // ---------- Removing Elements ----------
        students.remove("Charlie");
        System.out.println("After removing 'Charlie': " + students);

        // ---------- Iterating Over HashSet ----------
        System.out.println("\nAll students in the set:");
        for (String student : students) {
            System.out.println("- " + student);
        }

        // ---------- Size of HashSet ----------
        System.out.println("\nTotal unique students: " + students.size());

        // ---------- Clearing the HashSet ----------
        students.clear();
        System.out.println("After clearing: " + students);
    }
}
