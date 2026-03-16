package com.hotel.booking.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Room {

    @NotNull(message = "Room number is required")
    @Min(value = 1, message = "Room number must be between 1 and 9")
    @Max(value = 9, message = "Room number must be between 1 and 9")
    private Integer roomNumber;

    @NotBlank(message = "Room description is required")
    private String description;

    public Room() {}

    public Room(Integer roomNumber, String description) {
        this.roomNumber = roomNumber;
        this.description = description;
    }

    public Integer getRoomNumber() { return roomNumber; }
    public void setRoomNumber(Integer roomNumber) { this.roomNumber = roomNumber; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
