package com.example.chatdemo.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.Data;


@Document(collection = "attachments")
@Data
@Setter
@Getter
public class Attachment {
    @Id
    private String id;

    private String messageId;
    private String fileUrl;
    private String fileType;
    private Long size;
}

