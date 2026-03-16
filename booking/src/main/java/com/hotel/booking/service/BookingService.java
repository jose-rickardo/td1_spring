package com.hotel.booking.service;

import com.hotel.booking.exception.RoomAlreadyBookedException;
import com.hotel.booking.model.Booking;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {

    // In-memory storage (RAM)
    private final List<Booking> bookings = new ArrayList<>();

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public List<Booking> createBooking(Booking booking) {
        // Check if the room is already booked on the same date
        boolean alreadyBooked = bookings.stream().anyMatch(existing ->
                existing.getRoom().getRoomNumber().equals(booking.getRoom().getRoomNumber())
                && existing.getReservationDate().equals(booking.getReservationDate())
        );

        if (alreadyBooked) {
            throw new RoomAlreadyBookedException(
                    booking.getRoom().getRoomNumber(),
                    booking.getReservationDate().toString()
            );
        }

        bookings.add(booking);
        return bookings;
    }
}
