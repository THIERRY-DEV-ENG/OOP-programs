package Programs;
/*
public class AnalyzeBMI {
    public static String analyzeBMI(String name, double weight, double height, char gender) {
        if (weight <= 0 || height <= 0) {
            return "Invalid weight or height";
        }
        double bmi = weight / (height * height);
        String category;
        if (Character.toUpperCase(gender) == 'M') {
            if (bmi < 18.5) category = "Underweight";
            else if (bmi <= 24.9) category = "Normal";
            else if (bmi <= 29.9) category = "Overweight";
            else category = "Obese";
        } else {
            if (bmi < 18.5) category = "Underweight";
            else if (bmi <= 23.9) category = "Normal";
            else if (bmi <= 28.9) category = "Overweight";
            else category = "Obese";
        }
        return String.format("%s: BMI = %.1f (%s)", name, bmi, category);
    }

    public static void main(String[] args) {
        System.out.println(analyzeBMI("John", 70, 1.75, 'M')); // Output: John: BMI = 22.9 (Normal)
    }
}
 */

import java.util.Scanner;

public class AnalyzeBMI {
    public static String analyzeBMI(String name, double weight, double height, char gender) {
        if (weight <= 0 || height <= 0) {
            return "Invalid weight or height";
        }
        double bmi = weight / (height * height);
        String category;
        if (Character.toUpperCase(gender) == 'M') {
            if (bmi < 18.5) category = "Underweight";
            else if (bmi <= 24.9) category = "Normal";
            else if (bmi <= 29.9) category = "Overweight";
            else category = "Obese";
        } else {
            if (bmi < 18.5) category = "Underweight";
            else if (bmi <= 23.9) category = "Normal";
            else if (bmi <= 28.9) category = "Overweight";
            else category = "Obese";
        }
        return String.format("%s: BMI = %.1f (%s)", name, bmi, category);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        double weight, height;
        char gender;
        while (true) {
            System.out.print("Enter weight (kg): ");
            if (scanner.hasNextDouble()) {
                weight = scanner.nextDouble();
                if (weight > 0) break;
                System.out.println("Weight must be positive.");
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
        while (true) {
            System.out.print("Enter height (m): ");
            if (scanner.hasNextDouble()) {
                height = scanner.nextDouble();
                if (height > 0) break;
                System.out.println("Height must be positive.");
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
        while (true) {
            System.out.print("Enter gender (M/F): ");
            String input = scanner.nextLine().toUpperCase();
            if (input.length() == 1 && (input.charAt(0) == 'M' || input.charAt(0) == 'F')) {
                gender = input.charAt(0);
                break;
            }
            System.out.println("Invalid gender. Please enter M or F.");
        }
        System.out.println(analyzeBMI(name, weight, height, gender));
    }
}
