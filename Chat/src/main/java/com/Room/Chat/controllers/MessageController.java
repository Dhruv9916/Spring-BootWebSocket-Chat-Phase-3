package com.Room.Chat.controllers;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Room.Chat.dto.MessageResponse;
import com.Room.Chat.service.MessageService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
public class MessageController {

    private final MessageService messageService;

    /**
     * ✅ Get all messages of a room (by roomId)
     */
    @GetMapping("/{roomId}")
    public ResponseEntity<Page<MessageResponse>> getMessages(@PathVariable String roomId, Pageable pageable) {
        return ResponseEntity.ok(messageService.getMessagesByRoom(roomId, pageable));
    }
}
