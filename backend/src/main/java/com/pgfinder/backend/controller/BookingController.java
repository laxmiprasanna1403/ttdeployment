package com.pgfinder.backend.controller;

import com.pgfinder.backend.entity.Booking;
import com.pgfinder.backend.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BookingController {

    private final BookingService bookingService;

    public static class BookingRequest {
        public Long userId;
        public Long roomId;
    }

    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody BookingRequest payload) {
        Long userId = payload.userId;
        Long roomId = payload.roomId;
        
        if (userId == null || roomId == null) {
            return ResponseEntity.badRequest().body("userId and roomId are required.");
        }

        try {
            Booking booking = bookingService.bookRoom(userId, roomId);
            return new ResponseEntity<>(booking, HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
