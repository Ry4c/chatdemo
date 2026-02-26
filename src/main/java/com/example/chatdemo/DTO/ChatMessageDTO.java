package com.example.chatdemo.DTO;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ChatMessageDTO {
    private String senderID;
    private String content;
    private String conversationId;
    private LocalDateTime timestamp;
}