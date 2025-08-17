package org.example;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {

        // ---------- Creating a HashMap ----------
        System.out.println("=== HashMap Example ===");

        // Create a HashMap to store student names and their marks
        HashMap<String, Integer> studentMarks = new HashMap<>();

        // ---------- Adding Key-Value Pairs ----------
        studentMarks.put("Alice", 85);
        studentMarks.put("Bob", 90);
        studentMarks.put("Charlie", 78);
        studentMarks.put("Diana", 92);

        // Print the entire HashMap
        System.out.println("Student Marks: " + studentMarks);

        // ---------- Accessing Values ----------
        System.out.println("\nMarks of Bob: " + studentMarks.get("Bob"));

        // ---------- Modifying a Value ----------
        studentMarks.put("Bob", 95); // Updates Bob's marks
        System.out.println("Updated Marks of Bob: " + studentMarks.get("Bob"));

        // ---------- Removing a Key-Value Pair ----------
        studentMarks.remove("Charlie");
        System.out.println("\nAfter removing Charlie: " + studentMarks);

        // ---------- Checking if a Key or Value Exists ----------
        System.out.println("\nContains key 'Alice'? " + studentMarks.containsKey("Alice"));
        System.out.println("Contains value 92? " + studentMarks.containsValue(92));

        // ---------- Iterating Over HashMap ----------
        System.out.println("\nAll students and their marks:");
        for (Map.Entry<String, Integer> entry : studentMarks.entrySet()) {
            System.out.println("Student: " + entry.getKey() + ", Marks: " + entry.getValue());
        }

        // ---------- Size of HashMap ----------
        System.out.println("\nTotal students: " + studentMarks.size());

        // ---------- Clearing the HashMap ----------
        studentMarks.clear();
        System.out.println("After clearing: " + studentMarks);
    }
}
