package Programs;
/*
public class CompareReversals {
    public static int compareReversals(int a, int b, boolean display) {
        int revA = reverse(a);
        int revB = reverse(b);
        if (display) {
            System.out.println("Reversed " + a + ": " + revA);
            System.out.println("Reversed " + b + ": " + revB);
        }
        return Math.max(revA, revB);
    }

    private static int reverse(int num) {
        int reversed = 0;
        num = Math.abs(num);
        while (num > 0) {
            reversed = reversed * 10 + num % 10;
            num /= 10;
        }
        return reversed;
    }

    public static void main(String[] args) {
        System.out.println(compareReversals(123, 456, true)); // Output: Reversed 123: 321\nReversed 456: 654\n654
    }
}
 */

import java.util.Scanner;

public class CompareReversals {
    public static int compareReversals(int a, int b, boolean display) {
        int revA = reverse(a);
        int revB = reverse(b);
        if (display) {
            System.out.println("Reversed " + a + ": " + revA);
            System.out.println("Reversed " + b + ": " + revB);
        }
        return Math.max(revA, revB);
    }

    private static int reverse(int num) {
        int reversed = 0;
        num = Math.abs(num);
        while (num > 0) {
            reversed = reversed * 10 + num % 10;
            num /= 10;
        }
        return reversed;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a, b;
        boolean display;
        while (true) {
            System.out.print("Enter first number: ");
            if (scanner.hasNextInt()) {
                a = scanner.nextInt();
                break;
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
        while (true) {
            System.out.print("Enter second number: ");
            if (scanner.hasNextInt()) {
                b = scanner.nextInt();
                break;
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
        while (true) {
            System.out.print("Display reversals? (true/false): ");
            if (scanner.hasNextBoolean()) {
                display = scanner.nextBoolean();
                break;
            } else {
                System.out.println("Invalid input. Please enter true or false.");
                scanner.next();
            }
        }
        System.out.println("Larger reversed number: " + compareReversals(a, b, display));
    }
}