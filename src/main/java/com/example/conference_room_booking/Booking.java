package com.example.conference_room_booking;

import java.time.LocalDateTime;

public class Booking {
    public enum Status { ACTIVE, CANCELLED }

    private String bookingId;
    private User user;
    private ConferenceRoom room;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Status status;

    public Booking(String bookingId, User user, ConferenceRoom room, LocalDateTime startTime, LocalDateTime endTime) {
        this.bookingId = bookingId;
        this.user = user;
        this.room = room;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = Status.ACTIVE;
    }

    public String getBookingId() { return bookingId; }
    public User getUser() { return user; }
    public ConferenceRoom getRoom() { return room; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public Status getStatus() { return status; }

    public void cancel() {
        this.status = Status.CANCELLED;
    }
}

