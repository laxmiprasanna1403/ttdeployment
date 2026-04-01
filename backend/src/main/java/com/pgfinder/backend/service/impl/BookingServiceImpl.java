package com.pgfinder.backend.service.impl;

import com.pgfinder.backend.entity.Booking;
import com.pgfinder.backend.entity.Room;
import com.pgfinder.backend.entity.User;
import com.pgfinder.backend.exception.ResourceNotFoundException;
import com.pgfinder.backend.repository.BookingRepository;
import com.pgfinder.backend.repository.RoomRepository;
import com.pgfinder.backend.repository.UserRepository;
import com.pgfinder.backend.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;

    @Override
    public Booking bookRoom(Long userId, Long roomId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + roomId));

        if (!Boolean.TRUE.equals(room.getIsAvailable())) {
            throw new RuntimeException("Room is already booked or unavailable");
        }

        // Mark room as unavailable
        room.setIsAvailable(false);
        roomRepository.save(room);

        // Create booking
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setRoom(room);
        booking.setBookingDate(LocalDateTime.now());
        booking.setStatus("CONFIRMED");

        return bookingRepository.save(booking);
    }
}
