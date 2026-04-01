package com.pgfinder.backend.service.impl;

import com.pgfinder.backend.entity.Pg;
import com.pgfinder.backend.entity.Room;
import com.pgfinder.backend.exception.ResourceNotFoundException;
import com.pgfinder.backend.repository.PgRepository;
import com.pgfinder.backend.repository.RoomRepository;
import com.pgfinder.backend.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final PgRepository pgRepository;

    @Override
    public Room createRoom(Long pgId, Room room) {
        Pg pg = pgRepository.findById(pgId)
                .orElseThrow(() -> new ResourceNotFoundException("PG not found with id: " + pgId));
        
        room.setPg(pg);
        return roomRepository.save(room);
    }

    @Override
    public Room getRoomById(Long roomId) {
        return roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + roomId));
    }

    @Override
    public List<Room> getAllRoomsByPgId(Long pgId) {
        Pg pg = pgRepository.findById(pgId)
                .orElseThrow(() -> new ResourceNotFoundException("PG not found with id: " + pgId));
        
        return pg.getRooms();
    }

    @Override
    public Room updateRoom(Long roomId, Room roomDetails) {
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + roomId));

        room.setRoomType(roomDetails.getRoomType());
        room.setPrice(roomDetails.getPrice());
        room.setIsAvailable(roomDetails.getIsAvailable());

        return roomRepository.save(room);
    }

    @Override
    public void deleteRoom(Long roomId) {
        if (!roomRepository.existsById(roomId)) {
            throw new ResourceNotFoundException("Room not found with id: " + roomId);
        }
        roomRepository.deleteById(roomId);
    }
}
