package com.hotel.booking.service;

import com.hotel.booking.model.Booking;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {

    // In-memory storage
    private final List<Booking> bookings = new ArrayList<>();

    public List<Booking> getAllBookings() {
        return bookings;
    }

    /**
     * Checks if a room is already booked on the given date.
     */
    public boolean isRoomAlreadyBooked(int roomNumber, LocalDate date) {
        return bookings.stream().anyMatch(b ->
                b.getRoom().getRoomNumber() == roomNumber &&
                b.getReservationDate().equals(date)
        );
    }

    /**
     * Adds a booking. Returns the full list of bookings.
     * Throws IllegalStateException if the room is already booked on that date.
     */
    public List<Booking> addBooking(Booking booking) {
        if (isRoomAlreadyBooked(booking.getRoom().getRoomNumber(), booking.getReservationDate())) {
            throw new IllegalStateException("Room " + booking.getRoom().getRoomNumber()
                    + " is not available on " + booking.getReservationDate());
        }
        bookings.add(booking);
        return bookings;
    }
}
