package com.hotel.booking.exception;

public class RoomAlreadyBookedException extends RuntimeException {
    public RoomAlreadyBookedException(int roomNumber, String date) {
        super("Room " + roomNumber + " is not available on " + date);
    }
}
