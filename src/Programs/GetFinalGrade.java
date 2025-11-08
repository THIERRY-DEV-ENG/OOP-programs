package Programs;
/*
public class GetFinalGrade {
    public static String getFinalGrade(String studentName, double assignment, double midterm, double exam) {
        if (assignment < 0 || assignment > 100 || midterm < 0 || midterm > 100 || exam < 0 || exam > 100) {
            return "Invalid scores";
        }
        double score = 0.3 * assignment + 0.3 * midterm + 0.4 * exam;
        String grade;
        if (score >= 90) grade = "A";
        else if (score >= 80) grade = "B";
        else if (score >= 70) grade = "C";
        else if (score >= 60) grade = "D";
        else grade = "F";
        return String.format("%s - Final Score: %.1f (Grade %s)", studentName, score, grade);
    }

    public static void main(String[] args) {
        System.out.println(getFinalGrade("Alice", 85, 90, 88)); // Output: Alice - Final Score: 87.5 (Grade B)
    }
}
 */

import java.util.Scanner;

public class GetFinalGrade {
    public static String getFinalGrade(String studentName, double assignment, double midterm, double exam) {
        if (assignment < 0 || assignment > 100 || midterm < 0 || midterm > 100 || exam < 0 || exam > 100) {
            return "Invalid scores";
        }
        double score = 0.3 * assignment + 0.3 * midterm + 0.4 * exam;
        String grade;
        if (score >= 90) grade = "A";
        else if (score >= 80) grade = "B";
        else if (score >= 70) grade = "C";
        else if (score >= 60) grade = "D";
        else grade = "F";
        return String.format("%s - Final Score: %.1f (Grade %s)", studentName, score, grade);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();
        double assignment, midterm, exam;
        while (true) {
            System.out.print("Enter assignment score (0-100): ");
            if (scanner.hasNextDouble()) {
                assignment = scanner.nextDouble();
                if (assignment >= 0 && assignment <= 100) break;
                System.out.println("Score must be between 0 and 100.");
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
        while (true) {
            System.out.print("Enter midterm score (0-100): ");
            if (scanner.hasNextDouble()) {
                midterm = scanner.nextDouble();
                if (midterm >= 0 && midterm <= 100) break;
                System.out.println("Score must be between 0 and 100.");
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
        while (true) {
            System.out.print("Enter exam score (0-100): ");
            if (scanner.hasNextDouble()) {
                exam = scanner.nextDouble();
                if (exam >= 0 && exam <= 100) break;
                System.out.println("Score must be between 0 and 100.");
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
        System.out.println(getFinalGrade(studentName, assignment, midterm, exam));
    }
}
