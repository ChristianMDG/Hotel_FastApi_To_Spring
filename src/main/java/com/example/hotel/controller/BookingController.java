package com.example.hotel.controller;

import com.example.hotel.model.Booking;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private List<Booking> bookings = new ArrayList<>();
    private long idCounter = 1;

    @PostMapping
    public ResponseEntity<?> createBookings(@RequestBody List<Booking> newBookings) {

        for (Booking newBooking : newBookings) {

            if (newBooking.getRoomNumber() < 1 || newBooking.getRoomNumber() > 9) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Room number must be between 1 and 9");
            }

            for (Booking existing : bookings) {
                if (existing.getRoomNumber() == newBooking.getRoomNumber()
                        && existing.getStartTime().equals(newBooking.getStartTime())) {

                    return ResponseEntity
                            .status(HttpStatus.CONFLICT)
                            .body("Room already booked at this date");
                }
            }
            newBooking.setId(idCounter++);
            bookings.add(newBooking);
        }
        return ResponseEntity.ok(newBookings);
    }

    @GetMapping
    public List<Booking> getBookings() {
        return bookings;
    }
}