package com.example.conference_room_booking;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final BookingManager manager = new BookingManager();
    private static final Map<String, User> users = new HashMap<>();
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        System.out.println("Welcome to Conference Room Booking System");
        seedUsers();
        while (true) {
            System.out.println("\n0. Create User");
            System.out.println("1. Add Conference Room");
            System.out.println("2. Search Available Rooms");
            System.out.println("3. Book a Room");
            System.out.println("4. Cancel a Booking");
            System.out.println("5. View My Bookings");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());
            try {
                switch (choice) {
                    case 0: createUser(); break;
                    case 1: addRoom(); break;
                    case 2: searchRooms(); break;
                    case 3: bookRoom(); break;
                    case 4: cancelBooking(); break;
                    case 5: viewBookings(); break;
                    case 6: System.exit(0);
                    default: System.out.println("Invalid option");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void seedUsers() {
        users.put("u1", new User("u1", "Alice", "alice@example.com"));
        users.put("u2", new User("u2", "Bob", "bob@example.com"));
    }

    private static void createUser() {
        System.out.print("Enter new User ID: ");
        String userId = scanner.nextLine();
        if (users.containsKey(userId)) {
            System.out.println("User ID already exists. Please choose another.");
            return;
        }
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        users.put(userId, new User(userId, name, email));
        System.out.println("User created successfully.");
    }

    private static void addRoom() {
        System.out.print("Room ID: ");
        String id = scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Capacity: ");
        int cap = Integer.parseInt(scanner.nextLine());
        System.out.print("Equipment (comma separated): ");
        List<String> eq = Arrays.asList(scanner.nextLine().split(","));
        System.out.print("Location: ");
        String loc = scanner.nextLine();
        manager.addRoom(new ConferenceRoom(id, name, cap, eq, loc));
        System.out.println("Room added.");
    }

    private static void searchRooms() {
        System.out.print("Start (yyyy-MM-dd HH:mm): ");
        LocalDateTime start = LocalDateTime.parse(scanner.nextLine(), formatter);
        System.out.print("End (yyyy-MM-dd HH:mm): ");
        LocalDateTime end = LocalDateTime.parse(scanner.nextLine(), formatter);
        System.out.print("Min Capacity: ");
        int cap = Integer.parseInt(scanner.nextLine());
        System.out.print("Required Equipment (comma separated): ");
        List<String> eq = Arrays.asList(scanner.nextLine().split(","));
        List<ConferenceRoom> rooms = manager.searchRooms(start, end, cap, eq);
        if (rooms.isEmpty()) {
            System.out.println("No rooms available.");
        } else {
            for (ConferenceRoom r : rooms) {
                System.out.println(r.getRoomId() + ": " + r.getName() + ", Capacity: " + r.getCapacity() + ", Equip: " + r.getEquipment() + ", Loc: " + r.getLocation());
            }
        }
    }

    private static void bookRoom() {
        System.out.print("User ID: ");
        String userId = scanner.nextLine();
        User user = users.get(userId);
        if (user == null) {
            System.out.println("User not found. Would you like to create a new user? (y/n): ");
            String resp = scanner.nextLine().trim().toLowerCase();
            if (resp.equals("y") || resp.equals("yes")) {
                System.out.print("Enter name: ");
                String name = scanner.nextLine();
                System.out.print("Enter email: ");
                String email = scanner.nextLine();
                user = new User(userId, name, email);
                users.put(userId, user);
                System.out.println("User created. Proceeding with booking.");
            } else {
                System.out.println("Booking cancelled.");
                return;
            }
        }
        System.out.print("Room ID: ");
        String roomId = scanner.nextLine();
        System.out.print("Start (yyyy-MM-dd HH:mm): ");
        LocalDateTime start = LocalDateTime.parse(scanner.nextLine(), formatter);
        System.out.print("End (yyyy-MM-dd HH:mm): ");
        LocalDateTime end = LocalDateTime.parse(scanner.nextLine(), formatter);
        if (start.isBefore(LocalDateTime.now())) throw new IllegalArgumentException("Cannot book in the past");
        Booking booking = manager.bookRoom(userId, user, roomId, start, end);
        System.out.println("Booking successful. ID: " + booking.getBookingId());
    }

    private static void cancelBooking() {
        System.out.print("User ID: ");
        String userId = scanner.nextLine();
        System.out.print("Booking ID: ");
        String bookingId = scanner.nextLine();
        manager.cancelBooking(bookingId, userId);
        System.out.println("Booking cancelled.");
    }

    private static void viewBookings() {
        System.out.print("User ID: ");
        String userId = scanner.nextLine();
        List<Booking> bookings = manager.getUserBookings(userId);
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
        } else {
            for (Booking b : bookings) {
                System.out.println("ID: " + b.getBookingId() + ", Room: " + b.getRoom().getName() + ", From: " + b.getStartTime().format(formatter) + ", To: " + b.getEndTime().format(formatter) + ", Status: " + b.getStatus());
            }
        }
    }
}
