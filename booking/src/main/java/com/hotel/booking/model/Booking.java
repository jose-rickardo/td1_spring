package com.hotel.booking.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class Booking {

    @Valid
    @NotNull(message = "Customer information is required")
    private Customer customer;

    @Valid
    @NotNull(message = "Room information is required")
    private Room room;

    @NotNull(message = "Reservation date is required")
    @JsonFormat(pattern = "dd/MM/yyyy")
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
