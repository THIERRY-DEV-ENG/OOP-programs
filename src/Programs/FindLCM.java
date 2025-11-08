package Programs;
/*
public class FindLCM {
    public static int findLCMofThree(int a, int b, int c, boolean detailed) {
        int gcdAB = findGCD(a, b);
        int lcmAB = (a * b) / gcdAB;
        if (detailed) {
            System.out.println("GCD of " + a + " and " + b + ": " + gcdAB);
            System.out.println("LCM of " + a + " and " + b + ": " + lcmAB);
        }
        int gcdFinal = findGCD(lcmAB, c);
        int lcmFinal = (lcmAB * c) / gcdFinal;
        if (detailed) {
            System.out.println("GCD of " + lcmAB + " and " + c + ": " + gcdFinal);
            System.out.println("Final LCM: " + lcmFinal);
        }
        return lcmFinal;
    }

    private static int findGCD(int x, int y) {
        x = Math.abs(x);
        y = Math.abs(y);
        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }

    public static void main(String[] args) {
        System.out.println(findLCMofThree(12, 18, 24, true)); // Output: GCDs and LCM steps, then 72
    }
}
 */

import java.util.Scanner;

public class FindLCM {
    public static int findLCMofThree(int a, int b, int c, boolean detailed) {
        int gcdAB = findGCD(a, b);
        int lcmAB = (a * b) / gcdAB;
        if (detailed) {
            System.out.println("GCD of " + a + " and " + b + ": " + gcdAB);
            System.out.println("LCM of " + a + " and " + b + ": " + lcmAB);
        }
        int gcdFinal = findGCD(lcmAB, c);
        int lcmFinal = (lcmAB * c) / gcdFinal;
        if (detailed) {
            System.out.println("GCD of " + lcmAB + " and " + c + ": " + gcdFinal);
            System.out.println("Final LCM: " + lcmFinal);
        }
        return lcmFinal;
    }

    private static int findGCD(int x, int y) {
        x = Math.abs(x);
        y = Math.abs(y);
        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a, b, c;
        boolean detailed;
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
            System.out.print("Enter third number: ");
            if (scanner.hasNextInt()) {
                c = scanner.nextInt();
                break;
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
        while (true) {
            System.out.print("Show detailed steps? (true/false): ");
            if (scanner.hasNextBoolean()) {
                detailed = scanner.nextBoolean();
                break;
            } else {
                System.out.println("Invalid input. Please enter true or false.");
                scanner.next();
            }
        }
        System.out.println("LCM: " + findLCMofThree(a, b, c, detailed));
    }
}
