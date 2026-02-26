package com.example.chatdemo.services;

import com.example.chatdemo.DTO.AttachmentDTO;

import java.util.List;

public interface AttachmentService {
    AttachmentDTO addAttachment(AttachmentDTO dto);
    List<AttachmentDTO> getAttachmentsByMessage(String messageId);
}

