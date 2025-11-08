package Programs;
/*
import java.util.Scanner;

public class Cafeteria {
    private static String itemName;
    private static int price;
    private static int quantity;
    private static double total;
    private static double amountPaid;
    private static double balance;

    public static void selectItem() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter food item: ");
        itemName = scanner.nextLine();
        System.out.print("Enter price per item: ");
        price = scanner.nextInt();
        if (price <= 0) {
            System.out.println("Price must be positive");
            price = 0;
        }
    }

    public static void quantity() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter quantity: ");
        quantity = scanner.nextInt();
        if (quantity <= 0) {
            System.out.println("Quantity must be positive");
            quantity = 0;
        }
    }

    public static void calculateBill() {
        if (price == 0 || quantity == 0) return;
        total = price * quantity;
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
            System.out.println("Incomplete order details");
            return;
        }
        System.out.println("Receipt:");
        System.out.println("Item: " + itemName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Unit Price: " + price);
        System.out.println("Total: " + total);
        System.out.println("Amount Paid: " + amountPaid);
        System.out.println("Balance/Change: " + balance);
    }

    public static void main(String[] args) {
        selectItem();
        quantity();
        calculateBill();
        payment();
        displayReceipt();
    }
}
 */

import java.util.Scanner;

public class Cafeteria {
    private static String itemName;
    private static int price;
    private static int quantity;
    private static double total;
    private static double amountPaid;
    private static double balance;

    public static void selectItem() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter food item: ");
        itemName = scanner.nextLine();
        while (true) {
            System.out.print("Enter price per item: ");
            if (scanner.hasNextInt()) {
                price = scanner.nextInt();
                if (price > 0) break;
                System.out.println("Price must be positive.");
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
    }

    public static void quantity() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter quantity: ");
            if (scanner.hasNextInt()) {
                quantity = scanner.nextInt();
                if (quantity > 0) break;
                System.out.println("Quantity must be positive.");
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
    }

    public static void calculateBill() {
        if (price == 0 || quantity == 0) return;
        total = price * quantity;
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
            System.out.println("Incomplete order details");
            return;
        }
        System.out.println("Receipt:");
        System.out.println("Item: " + itemName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Unit Price: " + price);
        System.out.println("Total: " + total);
        System.out.println("Amount Paid: " + amountPaid);
        System.out.println("Balance/Change: " + balance);
    }

    public static void main(String[] args) {
        selectItem();
        quantity();
        calculateBill();
        payment();
        displayReceipt();
    }
}
