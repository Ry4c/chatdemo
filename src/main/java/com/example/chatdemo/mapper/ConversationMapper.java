package com.example.chatdemo.mapper;

import com.example.chatdemo.DTO.ConversationDTO;
import com.example.chatdemo.model.Conversation;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ConversationMapper {
    ConversationDTO toDTO(Conversation conversation);
    Conversation toEntity(ConversationDTO dto);
}
