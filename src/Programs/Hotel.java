package Programs;
/*
import java.util.Scanner;

public class Hotel {
    private static String customerName;
    private static String roomType;
    private static int nights;
    private static double roomRate;
    private static double total;
    private static double amountPaid;
    private static double balance;

    public static void bookRoom() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter customer name: ");
        customerName = scanner.nextLine();
        System.out.print("Enter room type (single/double/suite): ");
        roomType = scanner.nextLine().toLowerCase();
        if (!roomType.equals("single") && !roomType.equals("double") && !roomType.equals("suite")) {
            System.out.println("Invalid room type");
            roomType = null;
            return;
        }
        roomRate = roomType.equals("single") ? 50000 : roomType.equals("double") ? 80000 : 120000;
    }

    public static void stayDuration() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of nights: ");
        nights = scanner.nextInt();
        if (nights <= 0) {
            System.out.println("Number of nights must be positive");
            nights = 0;
        }
    }

    public static void calculateBill() {
        if (roomType == null || nights == 0) return;
        total = roomRate * nights;
    }

    public static void payment() {
        if (total == 0) return;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter amount paid: ");
        amountPaid = scanner.nextDouble();
        if (amountPaid < total) {
            System.out.println("Payment must be at least the total amount");
            amountPaid = 0;
            return;
        }
        balance = amountPaid - total;
    }

    public static void displayReceipt() {
        if (total == 0 || amountPaid == 0) {
            System.out.println("Incomplete booking details");
            return;
        }
        System.out.println("Receipt:");
        System.out.println("Customer: " + customerName);
        System.out.println("Room Type: " + roomType);
        System.out.println("Nights: " + nights);
        System.out.println("Total Amount: " + total);
        System.out.println("Amount Paid: " + amountPaid);
        System.out.println("Balance/Change: " + balance);
    }

    public static void main(String[] args) {
        bookRoom();
        stayDuration();
        calculateBill();
        payment();
        displayReceipt();
    }
}
 */

import java.util.Scanner;
    
public class Hotel {
    private static String customerName;
    private static String roomType;
    private static int nights;
    private static double roomRate;
    private static double total;
    private static double amountPaid;
    private static double balance;

    public static void bookRoom() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter customer name: ");
        customerName = scanner.nextLine();
        while (true) {
            System.out.print("Enter room type (single/double/suite): ");
            roomType = scanner.nextLine().toLowerCase();
            if (roomType.equals("single") || roomType.equals("double") || roomType.equals("suite")) {
                roomRate = roomType.equals("single") ? 50000 : roomType.equals("double") ? 80000 : 120000;
                break;
            }
            System.out.println("Invalid room type. Please enter single, double, or suite.");
        }
    }

    public static void stayDuration() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter number of nights: ");
            if (scanner.hasNextInt()) {
                nights = scanner.nextInt();
                if (nights > 0) break;
                System.out.println("Number of nights must be positive.");
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
    }

    public static void calculateBill() {
        if (roomType == null || nights == 0) return;
        total = roomRate * nights;
    }

    public static void payment() {
        if (total == 0) return;
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter amount paid: ");
            if (scanner.hasNextDouble()) {
                amountPaid = scanner.nextDouble();
                if (amountPaid >= total) {
                    balance = amountPaid - total;
                    break;
                }
                System.out.println("Payment must be at least the total amount (" + total + ").");
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
    }

    public static void displayReceipt() {
        if (total == 0 || amountPaid == 0) {
            System.out.println("Incomplete booking details");
            return;
        }
        System.out.println("Receipt:");
        System.out.println("Customer: " + customerName);
        System.out.println("Room Type: " + roomType);
        System.out.println("Nights: " + nights);
        System.out.println("Total Amount: " + total);
        System.out.println("Amount Paid: " + amountPaid);
        System.out.println("Balance/Change: " + balance);
    }

    public static void main(String[] args) {
        bookRoom();
        stayDuration();
        calculateBill();
        payment();
        displayReceipt();
    }
}
