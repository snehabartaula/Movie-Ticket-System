import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

// Main Class
public class Main {

    //  BASE CLASS (Inheritance)
    static class User {
        protected String name;
        protected String email;

        public User(String name, String email) {
            this.name = name;
            this.email = email;
        }

        public void displayUser() {
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
        }
    }

    //  CHILD CLASS
    static class Customer extends User {

        public Customer(String name, String email) {
            super(name, email);
        }

        @Override
        public void displayUser() {   // Polymorphism (Overriding)
            System.out.println("Customer Details:");
            super.displayUser();
        }
    }

    // MOVIE CLASS (Encapsulation)
    static class Movie {
        private String title;
        private String time;
        private double price;

        public Movie(String title, String time, double price) {
            this.title = title;
            this.time = time;
            this.price = price;
        }

        public String getTitle() {
            return title;
        }

        public String getTime() {
            return time;
        }

        public double getPrice() {
            return price;
        }
    }

    //  INTERFACE
    interface Payment {
        void pay(double amount);
    }

    // IMPLEMENTATION OF INTERFACE
    static class CreditCardPayment implements Payment {

        @Override
        public void pay(double amount) {
            System.out.println("Paid Rs. " + amount + " using Credit Card.");
        }
    }

    static class CashPayment implements Payment {

        @Override
        public void pay(double amount) {
            System.out.println("Paid Rs. " + amount + " using Cash.");
        }
    }

    //  CUSTOM EXCEPTION
    static class InvalidSeatException extends Exception {
        public InvalidSeatException(String message) {
            super(message);
        }
    }

    //  BOOKING CLASS
    static class Booking {
        private Customer customer;
        private Movie movie;
        private int seats;

        public Booking(Customer customer, Movie movie, int seats) throws InvalidSeatException {
            if (seats <= 0) {
                throw new InvalidSeatException("Seats must be greater than 0!");
            }
            this.customer = customer;
            this.movie = movie;
            this.seats = seats;
        }

        public void confirmBooking(Payment paymentMethod) {
            double total = seats * movie.getPrice();
            paymentMethod.pay(total);

            saveToFile();
        }

        // File Handling
        private void saveToFile() {
            try (FileWriter fw = new FileWriter("bookings.txt", true)) {
                fw.write(customer.name + " booked " + seats +
                        " tickets for " + movie.getTitle() + "\n");
            } catch (IOException e) {
                System.out.println("Error saving booking.");
            }
        }
    }

    //  MULTITHREADING
    static class BookingThread extends Thread {
        public void run() {
            System.out.println("Processing booking by " + Thread.currentThread().getName());
        }
    }

    //  MAIN METHOD
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(" MOVIE TICKET BOOKING SYSTEM ");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        Customer customer = new Customer(name, email);

        Movie movie = new Movie("Avengers", "6 PM", 500);

        System.out.println("\nMovie Selected: " + movie.getTitle());
        System.out.println("Show Time: " + movie.getTime());
        System.out.println("Price per Ticket: Rs. " + movie.getPrice());

        System.out.print("Enter number of seats: ");
        int seats = sc.nextInt();

        try {
            Booking booking = new Booking(customer, movie, seats);

            System.out.println("Choose Payment Method:");
            System.out.println("1. Credit Card");
            System.out.println("2. Cash");
            int choice = sc.nextInt();

            Payment paymentMethod;

            if (choice == 1) {
                paymentMethod = new CreditCardPayment();
            } else {
                paymentMethod = new CashPayment();
            }

            // Multithreading
            BookingThread t1 = new BookingThread();
            t1.start();

            booking.confirmBooking(paymentMethod);

            System.out.println("Booking Confirmed Successfully!");

        } catch (InvalidSeatException e) {
            System.out.println("Booking Failed: " + e.getMessage());
        }

        sc.close();
    }
}
