import java.io.*;
import java.util.*;

class Room {
    int roomNumber;
    String category;
    double price;
    boolean isAvailable;

    public Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isAvailable = true;
    }
}

class Reservation {
    int bookingID;
    String customerName;
    Room room;
    String checkIn;
    String checkOut;
    boolean isPaid;

    public Reservation(int bookingID, String customerName, Room room, String checkIn, String checkOut) {
        this.bookingID = bookingID;
        this.customerName = customerName;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.isPaid = false;
    }
}

class HotelManager {
    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Reservation> reservations = new ArrayList<>();
    int bookingCounter = 1;

    // Add sample rooms
    public void addSampleRooms() {
        rooms.add(new Room(101, "Standard", 50));
        rooms.add(new Room(102, "Deluxe", 100));
        rooms.add(new Room(103, "Suite", 200));
    }

    // Search available rooms by category
    public void searchRooms(String category) {
        System.out.println("Available " + category + " rooms:");
        for (Room r : rooms) {
            if (r.category.equalsIgnoreCase(category) && r.isAvailable) {
                System.out.println("Room " + r.roomNumber + " | Price: $" + r.price);
            }
        }
    }

    // Book room
    public void bookRoom(String customerName, int roomNumber, String checkIn, String checkOut) {
        for (Room r : rooms) {
            if (r.roomNumber == roomNumber && r.isAvailable) {
                Reservation res = new Reservation(bookingCounter++, customerName, r, checkIn, checkOut);
                reservations.add(res);
                r.isAvailable = false;
                System.out.println("Booking successful! Reservation ID: " + res.bookingID);
                return;
            }
        }
        System.out.println("Room not available!");
    }

    // Cancel booking
    public void cancelReservation(int bookingID) {
        for (Reservation res : reservations) {
            if (res.bookingID == bookingID) {
                res.room.isAvailable = true;
                reservations.remove(res);
                System.out.println("Reservation " + bookingID + " cancelled.");
                return;
            }
        }
        System.out.println("Reservation not found!");
    }

    // View booking details
    public void viewReservation(int bookingID) {
        for (Reservation res : reservations) {
            if (res.bookingID == bookingID) {
                System.out.println("\n--- Booking Details ---");
                System.out.println("Booking ID: " + res.bookingID);
                System.out.println("Customer: " + res.customerName);
                System.out.println("Room: " + res.room.roomNumber + " (" + res.room.category + ")");
                System.out.println("Check-in: " + res.checkIn);
                System.out.println("Check-out: " + res.checkOut);
                System.out.println("Paid: " + (res.isPaid ? "Yes" : "No"));
                return;
            }
        }
        System.out.println("Booking not found!");
    }

    // Simulate payment
    public void makePayment(int bookingID) {
        for (Reservation res : reservations) {
            if (res.bookingID == bookingID) {
                res.isPaid = true;
                System.out.println("Payment successful for Booking ID: " + bookingID);
                return;
            }
        }
        System.out.println("Booking not found!");
    }
}

public class HotelReservationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HotelManager manager = new HotelManager();
        manager.addSampleRooms();

        while (true) {
            System.out.println("\n--- Hotel Reservation System ---");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Reservation");
            System.out.println("5. Make Payment");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter room category (Standard/Deluxe/Suite): ");
                    String cat = sc.nextLine();
                    manager.searchRooms(cat);
                    break;
                case 2:
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter room number: ");
                    int roomNum = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter check-in date: ");
                    String in = sc.nextLine();
                    System.out.print("Enter check-out date: ");
                    String out = sc.nextLine();
                    manager.bookRoom(name, roomNum, in, out);
                    break;
                case 3:
                    System.out.print("Enter booking ID: ");
                    int cancelID = sc.nextInt();
                    manager.cancelReservation(cancelID);
                    break;
                case 4:
                    System.out.print("Enter booking ID: ");
                    int viewID = sc.nextInt();
                    manager.viewReservation(viewID);
                    break;
                case 5:
                    System.out.print("Enter booking ID: ");
                    int payID = sc.nextInt();
                    manager.makePayment(payID);
                    break;
                case 6:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
