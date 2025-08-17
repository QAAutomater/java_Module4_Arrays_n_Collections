package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ArraysDemo {
    public static void main(String[] args) {

        // ---------- 1D Array ----------
        System.out.println("=== 1D Array ===");

        // Declare and initialize a 1D array
        int[] scores = {85, 90, 78, 92, 88};

        // Access elements and print
        System.out.println("Student Scores:");
        for (int i = 0; i < scores.length; i++) {
            System.out.println("Student " + (i + 1) + ": " + scores[i]);
        }

        System.out.println(); // For spacing

        // ---------- 2D Array ----------
        System.out.println("=== 2D Array ===");

        // Declare and initialize a 2D array (3 students, 3 subjects)
        int[][] marks = {
                {85, 78, 90},  // Student 1
                {88, 76, 95},  // Student 2
                {92, 89, 84}   // Student 3
        };

        // Print marks using nested loops
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Student " + (i + 1) + " Marks:");
            for (int j = 0; j < marks[i].length; j++) {
                System.out.println("  Subject " + (j + 1) + ": " + marks[i][j]);
            }
        }
    }
}
