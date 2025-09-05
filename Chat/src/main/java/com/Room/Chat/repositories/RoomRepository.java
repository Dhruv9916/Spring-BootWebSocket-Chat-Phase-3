package com.Room.Chat.repositories;

import com.Room.Chat.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoomRepository extends JpaRepository<Room, Long> {
    Optional<Room> findByRoomId(String roomId); // for join & fetch
    boolean existsByRoomId(String roomId);      // to avoid duplicates
}
