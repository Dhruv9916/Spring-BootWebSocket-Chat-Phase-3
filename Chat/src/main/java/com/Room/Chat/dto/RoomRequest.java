package com.Room.Chat.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomRequest {

    @NotBlank(message = "Room ID cannot be empty")
    @Size(max = 100, message = "Room ID must be at most 100 characters")
    @Pattern(regexp = "^[A-Za-z0-9_-]{2,100}$", message = "Room ID must be alphanumeric, '-' or '_' allowed")
    private String roomId;
}
