package com.pgfinder.backend.service;

import com.pgfinder.backend.entity.Room;
import java.util.List;

public interface RoomService {
    Room createRoom(Long pgId, Room room);
    Room getRoomById(Long roomId);
    List<Room> getAllRoomsByPgId(Long pgId);
    Room updateRoom(Long roomId, Room roomDetails);
    void deleteRoom(Long roomId);
}
