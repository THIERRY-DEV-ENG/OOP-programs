package Programs;
/*
import java.util.Scanner;

public class Transport {
    private static String startPoint;
    private static String destination;
    private static int seats;
    private static double seatPrice;
    private static double totalFare;
    private static double amountPaid;
    private static double balance;

    public static void selectRoute() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter starting point: ");
        startPoint = scanner.nextLine();
        System.out.print("Enter destination: ");
        destination = scanner.nextLine();
        String route = (startPoint + "->" + destination).toLowerCase();
        if (route.equals("kigali->butare")) seatPrice = 2000;
        else if (route.equals("kigali->rubavu")) seatPrice = 3000;
        else {
            System.out.println("Invalid route");
            seatPrice = 0;
        }
    }

    public static void chooseSeats() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of seats: ");
        seats = scanner.nextInt();
        if (seats <= 0) {
            System.out.println("Number of seats must be positive");
            seats = 0;
        }
    }

    public static void calculateFare() {
        if (seatPrice == 0 || seats == 0) return;
        totalFare = seatPrice * seats;
    }

    public static void payment() {
        if (totalFare == 0) return;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter amount paid: ");
        amountPaid = scanner.nextDouble();
        if (amountPaid < totalFare) {
            System.out.println("Payment must be at least the total fare");
            amountPaid = 0;
            return;
        }
        balance = amountPaid - totalFare;
    }

    public static void displayTicket() {
        if (totalFare == 0 || amountPaid == 0) {
            System.out.println("Incomplete booking details");
            return;
        }
        System.out.println("Ticket Details:");
        System.out.println("Route: " + startPoint + " -> " + destination);
        System.out.println("Seats: " + seats);
        System.out.println("Price per Seat: " + seatPrice);
        System.out.println("Total Fare: " + totalFare);
        System.out.println("Amount Paid: " + amountPaid);
        System.out.println("Balance/Change: " + balance);
    }

    public static void main(String[] args) {
        selectRoute();
        chooseSeats();
        calculateFare();
        payment();
        displayTicket();
    }
}
 */

import java.util.Scanner;

public class Transport {
    private static String startPoint;
    private static String destination;
    private static int seats;
    private static double seatPrice;
    private static double totalFare;
    private static double amountPaid;
    private static double balance;

    public static void selectRoute() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter starting point: ");
        startPoint = scanner.nextLine();
        System.out.print("Enter destination: ");
        destination = scanner.nextLine();
        String route = (startPoint + "->" + destination).toLowerCase();
        while (true) {
            if (route.equals("kigali->butare")) {
                seatPrice = 2000;
                break;
            } else if (route.equals("kigali->rubavu")) {
                seatPrice = 3000;
                break;
            } else {
                System.out.println("Invalid route. Please enter Kigali->Butare or Kigali->Rubavu.");
                System.out.print("Enter starting point: ");
                startPoint = scanner.nextLine();
                System.out.print("Enter destination: ");
                destination = scanner.nextLine();
                route = (startPoint + "->" + destination).toLowerCase();
            }
        }
    }

    public static void chooseSeats() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter number of seats: ");
            if (scanner.hasNextInt()) {
                seats = scanner.nextInt();
                if (seats > 0) break;
                System.out.println("Number of seats must be positive.");
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next();
            }
        }
    }

    public static void calculateFare() {
        if (seatPrice == 0 || seats == 0) return;
        totalFare = seatPrice * seats;
    }

    public static void payment() {
        if (totalFare == 0) return;
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter amount paid: ");
            if (scanner.hasNextDouble()) {
                amountPaid = scanner.nextDouble();
                if (amountPaid >= totalFare) {
                    balance = amountPaid - totalFare;
                    break;
                }
                System.out.println("Payment must be at least the total fare (" + totalFare + ").");
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
    }

    public static void displayTicket() {
        if (totalFare == 0 || amountPaid == 0) {
            System.out.println("Incomplete booking details");
            return;
        }
        System.out.println("Ticket Details:");
        System.out.println("Route: " + startPoint + " -> " + destination);
        System.out.println("Seats: " + seats);
        System.out.println("Price per Seat: " + seatPrice);
        System.out.println("Total Fare: " + totalFare);
        System.out.println("Amount Paid: " + amountPaid);
        System.out.println("Balance/Change: " + balance);
    }

    public static void main(String[] args) {
        selectRoute();
        chooseSeats();
        calculateFare();
        payment();=
        displayTicket();
    }
}
