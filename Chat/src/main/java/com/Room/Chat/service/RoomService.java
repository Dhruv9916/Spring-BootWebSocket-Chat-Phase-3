package com.Room.Chat.service;

import com.Room.Chat.dto.RoomRequest;
import com.Room.Chat.dto.RoomResponse;
import com.Room.Chat.entities.Room;
import com.Room.Chat.repositories.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;

    /**
     * Create a new chat room (avoid duplicates)
     */
    public RoomResponse createRoom(RoomRequest request) {
        if (roomRepository.existsByRoomId(request.getRoomId())) {
            throw new IllegalArgumentException("Room already exists: " + request.getRoomId());
        }

        Room room = new Room();
        room.setRoomId(request.getRoomId());

        Room saved = roomRepository.save(room);
        return mapToResponse(saved);
    }

    /**
     * Join an existing room (fetch by roomId)
     */
    public RoomResponse joinRoom(String roomId) {
        Room room = roomRepository.findByRoomId(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room not found: " + roomId));

        return mapToResponse(room);
    }

    /**
     * Get all rooms
     */
    public List<RoomResponse> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * DTO Mapper: Room → RoomResponse
     */
    private RoomResponse mapToResponse(Room room) {
        RoomResponse response = new RoomResponse();
        response.setRoomId(room.getRoomId());
        response.setCreatedAt(room.getCreatedAt());
        return response;
    }
}
