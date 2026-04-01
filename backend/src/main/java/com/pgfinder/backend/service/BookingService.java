package com.pgfinder.backend.service;

import com.pgfinder.backend.entity.Booking;

public interface BookingService {
    Booking bookRoom(Long userId, Long roomId);
}
