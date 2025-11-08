package Programs;
/*
public class AnalyzePrimes {
    public static int analyzePrimesInRange(int start, int end, boolean showSum, boolean showCount) {
        if (start > end) {
            int temp = start;
            start = end;
            end = temp;
        }
        int count = 0;
        int sum = 0;
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.println(i);
                count++;
                sum += i;
            }
        }
        if (showSum) System.out.println("Sum: " + sum);
        if (showCount) System.out.println("Count: " + count);
        return count;
    }

    private static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(analyzePrimesInRange(10, 20, true, true)); // Output: 11\n13\n17\n19\nSum: 60\nCount: 4\n4
    }
}
 */

import java.util.Scanner;

public class AnalyzePrimes {
    public static int analyzePrimesInRange(int start, int end, boolean showSum, boolean showCount) {
        if (start > end) {
            int temp = start;
            start = end;
            end = temp;
        }
        int count = 0;
        int sum = 0;
        for (int i = start; i <= end; i++) {
            if (isPrime(i)) {
                System.out.println(i);
                count++;
                sum += i;
            }
        }
        if (showSum) System.out.println("Sum: " + sum);
        if (showCount) System.out.println("Count: " + count);
        return count;
    }

    private static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int start, end;
        boolean showSum, showCount;
        while (true) {
            System.out.print("Enter start number: ");
            if (scanner.hasNextInt()) {
                start = scanner.nextInt();
                break;
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
        while (true) {
            System.out.print("Enter end number: ");
            if (scanner.hasNextInt()) {
                end = scanner.nextInt();
                break;
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
        while (true) {
            System.out.print("Show sum? (true/false): ");
            if (scanner.hasNextBoolean()) {
                showSum = scanner.nextBoolean();
                break;
            } else {
                System.out.println("Invalid input. Please enter true or false.");
                scanner.next();
            }
        }
        while (true) {
            System.out.print("Show count? (true/false): ");
            if (scanner.hasNextBoolean()) {
                showCount = scanner.nextBoolean();
                break;
            } else {
                System.out.println("Invalid input. Please enter true or false.");
                scanner.next();
            }
        }
        analyzePrimesInRange(start, end, showSum, showCount);
    }
}
