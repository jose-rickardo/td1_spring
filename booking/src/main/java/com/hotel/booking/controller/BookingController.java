package com.hotel.booking.controller;

import com.hotel.booking.model.Booking;
import com.hotel.booking.service.BookingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
@Tag(name = "Booking", description = "Hotel room booking management")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    @Operation(summary = "Get all bookings", description = "Returns the list of all bookings stored in memory")
    @ApiResponse(responseCode = "200", description = "List of bookings retrieved successfully")
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @PostMapping
    @Operation(summary = "Create a booking", description = "Creates a new room booking. Returns 409 if room is already booked on that date. Returns 422 if room number is not between 1 and 9.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Booking created, returns updated booking list"),
        @ApiResponse(responseCode = "409", description = "Room already booked on this date"),
        @ApiResponse(responseCode = "422", description = "Validation error (e.g. room number not between 1 and 9)")
    })
    public ResponseEntity<List<Booking>> createBooking(@Valid @RequestBody Booking booking) {
        List<Booking> updatedList = bookingService.createBooking(booking);
        return ResponseEntity.ok(updatedList);
    }
}
