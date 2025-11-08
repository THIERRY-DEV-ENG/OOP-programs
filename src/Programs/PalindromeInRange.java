package Programs;
import java.util.Scanner;
/*
public class PalindromeInRange {
    public static int isPalindromeInRange(int start, int end, boolean printList) {
        if (start > end) {
            int temp = start;
            start = end;
            end = temp;
        }
        int count = 0;
        for (int i = start; i <= end; i++) {
            if (isPalindrome(i)) {
                count++;
                if (printList) {
                    System.out.println(i);
                }
            }
        }
        return count;
    }

    private static boolean isPalindrome(int num) {
        int original = num;
        int reversed = 0;
        while (num > 0) {
            reversed = reversed * 10 + num % 10;
            num /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        System.out.println(isPalindromeInRange(10, 20, true)); // Output: 11\nCount: 1
    }
}
 */

public class PalindromeInRange {
    public static int isPalindromeInRange(int start, int end, boolean printList) {
        if (start > end) {
            int temp = start;
            start = end;
            end = temp;
        }
        int count = 0;
        for (int i = start; i <= end; i++) {
            if (isPalindrome(i)) {
                count++;
                if (printList) {
                    System.out.println(i);
                }
            }
        }
        return count;
    }

    private static boolean isPalindrome(int num) {
        int original = num;
        int reversed = 0;
        while (num > 0) {
            reversed = reversed * 10 + num % 10;
            num /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int start, end;
        boolean printList;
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
            System.out.print("Print palindromes? (true/false): ");
            if (scanner.hasNextBoolean()) {
                printList = scanner.nextBoolean();
                break;
            } else {
                System.out.println("Invalid input. Please enter true or false.");
                scanner.next();
            }
        }



        System.out.println(isPalindromeInRange(10, 20, true));
    }
}

