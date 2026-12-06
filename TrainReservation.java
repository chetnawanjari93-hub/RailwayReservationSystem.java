
import java.util.ArrayList;
import java.util.Scanner;

class Ticket {
    int pnr;
    String name;
    int age;
    String source;
    String destination;
    int seatNo;

    Ticket(int pnr, String name, int age,
           String source, String destination, int seatNo) {
        this.pnr = pnr;
        this.name = name;
        this.age = age;
        this.source = source;
        this.destination = destination;
        this.seatNo = seatNo;
    }

    void display() {
        System.out.println("----------------------------");
        System.out.println("PNR Number  : " + pnr);
        System.out.println("Passenger   : " + name);
        System.out.println("Age         : " + age);
        System.out.println("From        : " + source);
        System.out.println("To          : " + destination);
        System.out.println("Seat Number : " + seatNo);
        System.out.println("----------------------------");
    }
}

public class RailwayReservationSystem {

    static ArrayList<Ticket> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static int pnrCounter = 1001;
    static final int TOTAL_SEATS = 10;

    static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    static void bookTicket() {

        if (bookings.size() >= TOTAL_SEATS) {
            System.out.println("Sorry! No seats available.");
            return;
        }

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        int age = readInt("Enter Age: ");

        System.out.print("Enter Source: ");
        String source = sc.nextLine();

        System.out.print("Enter Destination: ");
        String destination = sc.nextLine();

        int seatNo = 1;

        while (true) {
            boolean found = false;

            for (Ticket t : bookings) {
                if (t.seatNo == seatNo) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                break;
            }
            seatNo++;
        }

        Ticket ticket = new Ticket(
            pnrCounter++, name, age,
            source, destination, seatNo
        );

        bookings.add(ticket);

        System.out.println("\nTicket Booked Successfully!");
        ticket.display();
    }

    static void viewTickets() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        System.out.println("\n===== BOOKED TICKETS =====");

        for (Ticket t : bookings) {
            t.display();
        }
    }

    static void cancelTicket() {

        int pnr = readInt("Enter PNR Number: ");

        for (Ticket t : bookings) {
            if (t.pnr == pnr) {
                bookings.remove(t);
                System.out.println("Ticket Cancelled Successfully!");
                return;
            }
        }

        System.out.println("Invalid PNR Number!");
    }

    static void availableSeats() {

        int available = TOTAL_SEATS - bookings.size();

        System.out.println("Total Seats     : " + TOTAL_SEATS);
        System.out.println("Booked Seats    : " + bookings.size());
        System.out.println("Available Seats : " + available);
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("   RAILWAY RESERVATION SYSTEM");
            System.out.println("================================");
            System.out.println("1. Book Ticket");
            System.out.println("2. View Booked Tickets");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Check Available Seats");
            System.out.println("5. Exit");

            choice = readInt("Enter Your Choice: ");

            switch (choice) {

                case 1:
                    bookTicket();
                    break;

                case 2:
                    viewTickets();
                    break;

                case 3:
                    cancelTicket();
                    break;

                case 4:
                    availableSeats();
                    break;

                case 5:
                    System.out.println("Thank You for Using Railway Reservation System!");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
