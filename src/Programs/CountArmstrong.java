package Programs;
/*
public class CountArmstrong {
    public static int countArmstrongNumbers(int start, int end, boolean showNumbers, int power) {
        if (start > end) {
            int temp = start;
            start = end;
            end = temp;
        }
        int count = 0;
        for (int i = start; i <= end; i++) {
            if (isArmstrong(i, power)) {
                count++;
                if (showNumbers) {
                    System.out.println(i);
                }
            }
        }
        return count;
    }

    private static boolean isArmstrong(int num, int power) {
        if (power == 0) {
            power = String.valueOf(num).length();
        }
        int sum = 0;
        int temp = num;
        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, power);
            temp /= 10;
        }
        return sum == num;
    }

    public static void main(String[] args) {
        System.out.println(countArmstrongNumbers(1, 1000, true, 0)); // Output: 1\n2\n3\n...\nCount: 9
    }
}
 */

import java.util.Scanner;

public class CountArmstrong {
    public static int countArmstrongNumbers(int start, int end, boolean showNumbers, int power) {
        if (start > end) {
            int temp = start;
            start = end;
            end = temp;
        }
        int count = 0;
        for (int i = start; i <= end; i++) {
            if (isArmstrong(i, power)) {
                count++;
                if (showNumbers) {
                    System.out.println(i);
                }
            }
        }
        return count;
    }

    private static boolean isArmstrong(int num, int power) {
        if (power == 0) {
            power = String.valueOf(num).length();
        }
        int sum = 0;
        int temp = num;
        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, power);
            temp /= 10;
        }
        return sum == num;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int start, end, power;
        boolean showNumbers;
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
            System.out.print("Show numbers? (true/false): ");
            if (scanner.hasNextBoolean()) {
                showNumbers = scanner.nextBoolean();
                break;
            } else {
                System.out.println("Invalid input. Please enter true or false.");
                scanner.next();
            }
        }
        while (true) {
            System.out.print("Enter power (0 for default): ");
            if (scanner.hasNextInt()) {
                power = scanner.nextInt();
                if (power >= 0) break;
                System.out.println("Power must be non-negative.");
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
        System.out.println("Armstrong count: " + countArmstrongNumbers(start, end, showNumbers, power));
    }
}
