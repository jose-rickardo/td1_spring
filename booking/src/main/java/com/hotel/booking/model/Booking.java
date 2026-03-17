package com.hotel.booking.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class Booking {

    @NotNull(message = "Customer is required")
    @Valid
    private Customer customer;

    @NotNull(message = "Room is required")
    @Valid
    private Room room;

    @NotNull(message = "Reservation date is required")
    private LocalDate reservationDate;

    public Booking() {}

    public Booking(Customer customer, Room room, LocalDate reservationDate) {
        this.customer = customer;
        this.room = room;
        this.reservationDate = reservationDate;
    }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Room getRoom() { return room; }
    public void setRoom(Room room) { this.room = room; }

    public LocalDate getReservationDate() { return reservationDate; }
    public void setReservationDate(LocalDate reservationDate) { this.reservationDate = reservationDate; }
}
