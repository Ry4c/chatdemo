package com.example.chatdemo.mapper;

import com.example.chatdemo.DTO.MessageDTO;
import com.example.chatdemo.model.Message;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MessageMapper {
    MessageDTO toDTO(Message message);
    Message toEntity(MessageDTO dto);
}

