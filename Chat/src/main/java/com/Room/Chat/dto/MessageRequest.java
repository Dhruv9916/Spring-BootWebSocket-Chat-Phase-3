package com.Room.Chat.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MessageRequest {

    @NotBlank(message = "Message content cannot be empty")
    @Size(max = 1000, message = "Message must be at most 1000 characters")
    private String content;

    @NotBlank(message = "Sender cannot be empty")
    @Size(max = 100, message = "Sender must be at most 100 characters")
    private String sender;

    @NotBlank(message = "Room ID cannot be empty")
    @Size(max = 100)
    @Pattern(regexp = "^[A-Za-z0-9_-]{2,100}$")
    private String roomId;
}
