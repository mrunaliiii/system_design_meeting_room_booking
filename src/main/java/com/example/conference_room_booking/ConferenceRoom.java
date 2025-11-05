package com.example.conference_room_booking;

import java.util.*;

public class ConferenceRoom {
    private String roomId;
    private String name;
    private int capacity;
    private List<String> equipment;
    private String location;
    private List<Booking> bookings;

    public ConferenceRoom(String roomId, String name, int capacity, List<String> equipment, String location) {
        this.roomId = roomId;
        this.name = name;
        this.capacity = capacity;
        this.equipment = equipment;
        this.location = location;
        this.bookings = new ArrayList<>();
    }

    public String getRoomId() { return roomId; }
    public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public List<String> getEquipment() { return equipment; }
    public String getLocation() { return location; }
    public List<Booking> getBookings() { return bookings; }

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public void removeBooking(Booking booking) {
        bookings.remove(booking);
    }
}

