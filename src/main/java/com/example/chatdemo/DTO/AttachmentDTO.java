package com.example.chatdemo.DTO;
import lombok.Data;

@Data
public class AttachmentDTO {
    private String id;
    private String messageId;
    private String fileUrl;
    private String fileType;
}
