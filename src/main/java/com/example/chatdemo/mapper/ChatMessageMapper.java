package com.example.chatdemo.mapper;

import com.example.chatdemo.DTO.ChatMessageDTO;
import com.example.chatdemo.model.Message;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ChatMessageMapper {
//    @Mapping(source = "senderId", target = "senderId")
//    @Mapping(source = "conversationId", target = "conversationId")
    ChatMessageDTO toDTO(Message message);
}

