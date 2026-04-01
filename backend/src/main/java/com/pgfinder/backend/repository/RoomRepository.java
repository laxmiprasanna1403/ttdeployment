package com.pgfinder.backend.repository;

import com.pgfinder.backend.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByPgId(Long pgId);
}
