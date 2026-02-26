package com.example.chatdemo.mapper;

import com.example.chatdemo.DTO.AttachmentDTO;
import com.example.chatdemo.model.Attachment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AttachmentMapper {
    AttachmentDTO toDTO(Attachment attachment);
    Attachment toEntity(AttachmentDTO dto);
}

