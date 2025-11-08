package Programs;
/*
public class SumOfDigits {
    public static  int SumOfDigitsInRange(int start ,int end) {
        if (start > end) {
            int temp = start;
            start = end;
            end = temp;
        }
        int totalSum = 0;
        for (int i = start; i <= end; i++) {
            int num = Math.abs(i);
            while (num > 0) {
                totalSum += num % 10;
                num /= 10;
            }
        }
        return totalSum;
    }
        public static void main(String[] args) {
            System.out.println(SumOfDigitsInRange(12, 15));
    }
}

 */
import java.util.Scanner;

public class SumOfDigits {
    public static int sumOfDigitsInRange(int start, int end) {
        if (start > end) {
            int temp = start;
            start = end;
            end = temp;
        }
        int totalSum = 0;
        for (int i = start; i <= end; i++) {
            int num =Math.abs (i);
            while (num > 0) {
                totalSum += num % 10;
                num /= 10;
            }
        }
        return totalSum;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int start, end;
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
        System.out.println("Sum of digits: " + sumOfDigitsInRange(start, end));
    }
}


