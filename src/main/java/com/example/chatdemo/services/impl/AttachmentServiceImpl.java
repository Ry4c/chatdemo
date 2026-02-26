package com.example.chatdemo.services.impl;
import com.example.chatdemo.DTO.AttachmentDTO;
import com.example.chatdemo.mapper.AttachmentMapper;
import com.example.chatdemo.repository.AttachmentRepository;
import com.example.chatdemo.services.AttachmentService;
import com.example.chatdemo.model.Attachment;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AttachmentServiceImpl implements AttachmentService {
    private final AttachmentRepository attachmentRepository;
    private final AttachmentMapper attachmentMapper;

    public AttachmentServiceImpl(AttachmentRepository attachmentRepository,
                                 AttachmentMapper attachmentMapper) {
        this.attachmentRepository = attachmentRepository;
        this.attachmentMapper = attachmentMapper;
    }

    @Override
    public AttachmentDTO addAttachment(AttachmentDTO dto) {
        Attachment attachment = attachmentMapper.toEntity(dto);
        Attachment saved = attachmentRepository.save(attachment);
        return attachmentMapper.toDTO(saved);
    }

    @Override
    public List<AttachmentDTO> getAttachmentsByMessage(String messageId) {
        return attachmentRepository.findByMessageId(messageId)
                .stream()
                .map(attachmentMapper::toDTO)
                .collect(Collectors.toList());
    }
}

