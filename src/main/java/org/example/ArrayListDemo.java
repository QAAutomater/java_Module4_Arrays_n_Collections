package org.example;

import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {

        // ---------- Creating and Initializing an ArrayList ----------
        System.out.println("=== ArrayList Example ===");

        // Create an ArrayList to store student names
        ArrayList<String> students = new ArrayList<>();

        // Add elements to the ArrayList
        students.add("Alice");
        students.add("Bob");
        students.add("Charlie");
        students.add("Diana");

        // Print the entire ArrayList
        System.out.println("Student List: " + students);

        // ---------- Accessing Elements ----------
        System.out.println("\nFirst student: " + students.get(0));  // Index starts at 0

        // ---------- Modifying Elements ----------
        students.set(1, "Brian");  // Replace "Bob" with "Brian"
        System.out.println("After modification: " + students);

        // ---------- Removing Elements ----------
        students.remove("Charlie");       // Remove by value
        students.remove(2);               // Remove by index (removes "Diana")
        System.out.println("After removal: " + students);

        // ---------- Looping Through ArrayList ----------
        System.out.println("\nStudents in the list:");
        for (String student : students) {
            System.out.println("- " + student);
        }

        // ---------- Size of ArrayList ----------
        System.out.println("\nTotal students: " + students.size());

        // ---------- Checking if list contains an element ----------
        if (students.contains("Alice")) {
            System.out.println("Alice is in the list.");
        } else {
            System.out.println("Alice is not in the list.");
        }

        // ---------- Clearing the ArrayList ----------
        students.clear();
        System.out.println("\nAfter clearing: " + students);
    }
}
