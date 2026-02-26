package com.example.chatdemo.DTO;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class ConversationDTO {
    private Long id;
    private String title;
    private LocalDateTime createdAt;
    private Set<UserDTO> participants;
}