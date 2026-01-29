package com.xyz.xyzcineconnect.controller;


import com.xyz.xyzcineconnect.model.Booking;
import com.xyz.xyzcineconnect.model.request.BookingRequest;
import com.xyz.xyzcineconnect.service.impl.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody BookingRequest request) {
        Booking booking = bookingService.bookTickets(
                request.getShowId(),
                request.getCustomerId(),
                String.join(",", request.getSeatIds()),
                request.getTotalAmount()
        );
        return ResponseEntity.ok(booking);
    }
}