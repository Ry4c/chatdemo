package com.example.chatdemo.DTO;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class MessageDTO {
    private String id;
    private Long senderId;
    private Long conversationId;
    private String content;
    private LocalDateTime timestamp;
}