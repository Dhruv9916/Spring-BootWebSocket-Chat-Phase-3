package com.Room.Chat.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.Room.Chat.dto.MessageRequest;
import com.Room.Chat.dto.MessageResponse;
import com.Room.Chat.entities.Message;
import com.Room.Chat.entities.Room;
import com.Room.Chat.repositories.MessageRepository;
import com.Room.Chat.repositories.RoomRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MessageService {

    private final MessageRepository messageRepository;
    private final RoomRepository roomRepository;

    // Save a new message to a room
    public MessageResponse sendMessage(MessageRequest request) {
        Room room = roomRepository.findByRoomId(request.getRoomId())
                .orElseThrow(() -> new IllegalArgumentException("Room not found: " + request.getRoomId()));

        Message message = new Message();
        message.setRoom(room);
        message.setSender(request.getSender());
        message.setContent(request.getContent());

        Message saved = messageRepository.save(message);
        return mapToResponse(saved);
    }

//    // Get all messages of a room
//    public List<MessageResponse> getMessagesByRoom(String roomId) {
//        Room room = roomRepository.findByRoomId(roomId)
//                .orElseThrow(() -> new IllegalArgumentException("Room not found: " + roomId));
//
//        return messageRepository.findByRoomOrderByCreatedAtAsc(room).stream()
//                .map(this::mapToResponse)
//                .collect(Collectors.toList());
//    }

    // Get paginated messages of a room
    public Page<MessageResponse> getMessagesByRoom(String roomId, Pageable pageable) {
        Room room = roomRepository.findByRoomId(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room not found: " + roomId));

        return messageRepository.findByRoomOrderByCreatedAtAsc(room, pageable)
                .map(this::mapToResponse);
    }

    // Mapper: Message → MessageResponse
    private MessageResponse mapToResponse(Message message) {
        MessageResponse response = new MessageResponse();
        response.setSender(message.getSender());
        response.setContent(message.getContent());
        response.setCreatedAt(message.getCreatedAt());
        response.setRoomId(message.getRoom().getRoomId()); // optional but useful for frontend
        return response;
    }
}





