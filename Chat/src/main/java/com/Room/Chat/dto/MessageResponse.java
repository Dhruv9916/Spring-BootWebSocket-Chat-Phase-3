package com.Room.Chat.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MessageResponse {
    private String content;
    private String sender;
    private LocalDateTime createdAt; // ✅ same as entity
    private String roomId;
}