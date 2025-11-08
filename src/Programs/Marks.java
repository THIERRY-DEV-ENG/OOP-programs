package Programs;
/*
import java.util.Scanner;

public class Marks {
    private static String studentName;
    private static int[] marks = new int[3];
    private static int total;
    private static double average;
    private static String grade;
    private static boolean passed;

    public static void enterMarks() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student name: ");
        studentName = scanner.nextLine();
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter mark for subject " + (i + 1) + ": ");
            marks[i] = scanner.nextInt();
            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Marks must be between 0 and 100");
                marks[i] = 0;
            }
        }
    }

    public static void calculateTotal() {
        total = marks[0] + marks[1] + marks[2];
        average = total / 3.0;
    }

    public static void calculateGrade() {
        if (average >= 90) grade = "A";
        else if (average >= 80) grade = "B";
        else if (average >= 70) grade = "C";
        else if (average >= 60) grade = "D";
        else grade = "F";
    }

    public static void checkPass() {
        passed = marks[0] >= 50 && marks[1] >= 50 && marks[2] >= 50;
    }

    public static void displayReport() {
        System.out.println("Report for " + studentName);
        for (int i = 0; i < 3; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }
        System.out.println("Total: " + total);
        System.out.printf("Average: %.1f\n", average);
        System.out.println("Grade: " + grade);
        System.out.println("Status: " + (passed ? "Pass" : "Fail"));
    }

    public static void main(String[] args) {
        enterMarks();
        calculateTotal();
        calculateGrade();
        checkPass();
        displayReport();
    }
}
 */

import java.util.Scanner;

public class Marks {
    private static String studentName;
    private static int[] marks = new int[3];
    private static int total;
    private static double average;
    private static String grade;
    private static boolean passed;

    public static void enterMarks() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student name: ");
        studentName = scanner.nextLine();
        for (int i = 0; i < 3; i++) {
            while (true) {
                System.out.print("Enter mark for subject " + (i + 1) + " (0-100): ");
                if (scanner.hasNextInt()) {
                    marks[i] = scanner.nextInt();
                    if (marks[i] >= 0 && marks[i] <= 100) break;
                    System.out.println("Marks must be between 0 and 100.");
                } else {
                    System.out.println("Invalid input. Please enter an integer.");
                    scanner.next();
                }
            }
        }
    }

    public static void calculateTotal() {
        total = marks[0] + marks[1] + marks[2];
        average = total / 3.0;
    }

    public static void calculateGrade() {
        if (average >= 90) grade = "A";
        else if (average >= 80) grade = "B";
        else if (average >= 70) grade = "C";
        else if (average >= 60) grade = "D";
        else grade = "F";
    }

    public static void checkPass() {
        passed = marks[0] >= 50 && marks[1] >= 50 && marks[2] >= 50;
    }

    public static void displayReport() {
        System.out.println("Report for " + studentName);
        for (int i = 0; i < 3; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }
        System.out.println("Total: " + total);
        System.out.printf("Average: %.1f\n", average);
        System.out.println("Grade: " + grade);
        System.out.println("Status: " + (passed ? "Pass" : "Fail"));
    }

    public static void main(String[] args) {
        enterMarks();
        calculateTotal();
        calculateGrade();
        checkPass();
        displayReport();
    }
}
