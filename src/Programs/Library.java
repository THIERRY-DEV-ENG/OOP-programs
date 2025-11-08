package Programs;
/*
import java.util.Scanner;

public class Library {
    private static String bookTitle;
    private static int daysOverdue;
    private static final int FINE_PER_DAY = 500;
    private static double fine;
    private static double discount;
    private static double totalPayable;
    private static double amountPaid;
    private static double balance;

    public static void enterBookDetails() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter book title: ");
        bookTitle = scanner.nextLine();
        System.out.print("Enter days overdue: ");
        daysOverdue = scanner.nextInt();
        if (daysOverdue < 0) {
            System.out.println("Days overdue cannot be negative");
            daysOverdue = 0;
        }
    }

    public static void calculateFine() {
        fine = daysOverdue * FINE_PER_DAY;
    }

    public static void applyDiscount() {
        if (fine > 5000) {
            discount = fine * 0.1;
        } else {
            discount = 0;
        }
        totalPayable = fine - discount;
    }

    public static void payment() {
        if (totalPayable == 0) return;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter amount paid: ");
        amountPaid = scanner.nextDouble();
        if (amountPaid < totalPayable) {
            System.out.println("Payment must be at least the total payable");
            amountPaid = 0;
            return;
        }
        balance = amountPaid - totalPayable;
    }

    public static void displayReceipt() {
        if (totalPayable == 0 || amountPaid == 0) {
            System.out.println("Incomplete fine details");
            return;
        }
        System.out.println("Receipt:");
        System.out.println("Book Title: " + bookTitle);
        System.out.println("Days Overdue: " + daysOverdue);
        System.out.println("Fine: " + fine);
        System.out.println("Discount: " + discount);
        System.out.println("Total Payable: " + totalPayable);
        System.out.println("Amount Paid: " + amountPaid);
        System.out.println("Balance/Change: " + balance);
    }

    public static void main(String[] args) {
        enterBookDetails();
        calculateFine();
        applyDiscount();
        payment();
        displayReceipt();
    }
}
 */
import java.util.Scanner;

public class Library {
    private static String bookTitle;
    private static int daysOverdue;
    private static final int FINE_PER_DAY = 500;
    private static double fine;
    private static double discount;
    private static double totalPayable;
    private static double amountPaid;
    private static double balance;

    public static void enterBookDetails() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter book title: ");
        bookTitle = scanner.nextLine();
        while (true) {
            System.out.print("Enter days overdue: ");
            if (scanner.hasNextInt()) {
                daysOverdue = scanner.nextInt();
                if (daysOverdue >= 0) break;
                System.out.println("Days overdue cannot be negative.");
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
    }

    public static void calculateFine() {
        fine = daysOverdue * FINE_PER_DAY;
    }

    public static void applyDiscount() {
        if (fine > 5000) {
            discount = fine * 0.1;
        } else {
            discount = 0;
        }
        totalPayable = fine - discount;
    }

    public static void payment() {
        if (totalPayable == 0) return;
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter amount paid: ");
            if (scanner.hasNextDouble()) {
                amountPaid = scanner.nextDouble();
                if (amountPaid >= totalPayable) {
                    balance = amountPaid - totalPayable;
                    break;
                }
                System.out.println("Payment must be at least the total payable (" + totalPayable + ").");
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
    }

    public static void displayReceipt() {
        if (totalPayable == 0 || amountPaid == 0) {
            System.out.println("Incomplete fine details");
            return;
        }
        System.out.println("Receipt:");
        System.out.println("Book Title: " + bookTitle);
        System.out.println("Days Overdue: " + daysOverdue);
        System.out.println("Fine: " + fine);
        System.out.println("Discount: " + discount);
        System.out.println("Total Payable: " + totalPayable);
        System.out.println("Amount Paid: " + amountPaid);
        System.out.println("Balance/Change: " + balance);
    }

    public static void main(String[] args) {
        enterBookDetails();
        calculateFine();
        applyDiscount();
        payment();
        displayReceipt();
    }
}
