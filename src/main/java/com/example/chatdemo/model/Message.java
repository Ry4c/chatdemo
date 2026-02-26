package com.example.chatdemo.model;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;
import java.time.LocalDateTime;

@Document(collection = "messages")
@Data
@Setter
@Getter
public class Message {
    @Id
    private String id;

    private Long senderId;
    private Long conversationId;
    private String content;
    private LocalDateTime timestamp;
}
