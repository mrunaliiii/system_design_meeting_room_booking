package com.example.conference_room_booking;

import java.time.LocalDateTime;
import java.util.*;

public class BookingManager {
    private Map<String, ConferenceRoom> rooms = new HashMap<>();
    private Map<String, Booking> bookings = new HashMap<>();
    private Map<String, List<Booking>> userBookings = new HashMap<>();

    public void addRoom(ConferenceRoom room) {
        rooms.put(room.getRoomId(), room);
    }

    public List<ConferenceRoom> searchRooms(LocalDateTime start, LocalDateTime end, int minCapacity, List<String> requiredEquipment) {
        List<ConferenceRoom> available = new ArrayList<>();
        for (ConferenceRoom room : rooms.values()) {
            if (room.getCapacity() < minCapacity) continue;
            if (!room.getEquipment().containsAll(requiredEquipment)) continue;
            boolean isFree = true;
            for (Booking b : room.getBookings()) {
                if (b.getStatus() == Booking.Status.ACTIVE && !(end.isBefore(b.getStartTime()) || start.isAfter(b.getEndTime()))) {
                    isFree = false;
                    break;
                }
            }
            if (isFree) available.add(room);
        }
        return available;
    }

    public Booking bookRoom(String userId, User user, String roomId, LocalDateTime start, LocalDateTime end) {
        ConferenceRoom room = rooms.get(roomId);
        if (room == null) throw new IllegalArgumentException("Room not found");
        for (Booking b : room.getBookings()) {
            if (b.getStatus() == Booking.Status.ACTIVE && !(end.isBefore(b.getStartTime()) || start.isAfter(b.getEndTime()))) {
                throw new IllegalArgumentException("Room already booked for this slot");
            }
        }
        String bookingId = UUID.randomUUID().toString();
        Booking booking = new Booking(bookingId, user, room, start, end);
        room.addBooking(booking);
        bookings.put(bookingId, booking);
        userBookings.computeIfAbsent(userId, k -> new ArrayList<>()).add(booking);
        return booking;
    }

    public void cancelBooking(String bookingId, String userId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null || !booking.getUser().getUserId().equals(userId)) {
            throw new IllegalArgumentException("Invalid booking or user");
        }
        if (booking.getStatus() == Booking.Status.CANCELLED) {
            throw new IllegalArgumentException("Booking already cancelled");
        }
        booking.cancel();
        booking.getRoom().removeBooking(booking);
    }

    public List<Booking> getUserBookings(String userId) {
        return userBookings.getOrDefault(userId, Collections.emptyList());
    }

    public Map<String, ConferenceRoom> getRooms() { return rooms; }
}

