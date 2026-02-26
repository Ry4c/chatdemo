package com.example.chatdemo.services;
import com.example.chatdemo.DTO.ConversationDTO;

import java.util.List;

public interface ConversationService {
    ConversationDTO getConversationById(Long id);
    List<ConversationDTO> getAllConversations();
    ConversationDTO createConversation(ConversationDTO dto);
}

