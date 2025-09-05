package com.Room.Chat.repositories;

import com.Room.Chat.entities.Message;
import com.Room.Chat.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByRoomOrderByCreatedAtAsc(Room room); // get all messages of a room

    Page<Message> findByRoomOrderByCreatedAtAsc(Room room, Pageable pageable);
}
