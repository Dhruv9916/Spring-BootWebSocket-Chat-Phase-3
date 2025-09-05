package com.Room.Chat.controllers;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.Room.Chat.dto.MessageRequest;
import com.Room.Chat.dto.MessageResponse;
import com.Room.Chat.service.MessageService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ChatWebSocketController {
    private final MessageService messageService;
    private final SimpMessagingTemplate messagingTemplate;

    // Clients send message to /app/chat.sendMessage
    @MessageMapping("/chat.sendMessage")
    public void sendMessage(MessageRequest request) {
        MessageResponse response = messageService.sendMessage(request);
        messagingTemplate.convertAndSend("/topic/rooms/" + request.getRoomId(), response);
    }
}
