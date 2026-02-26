package com.example.chatdemo.services.impl;
import com.example.chatdemo.DTO.ConversationDTO;
import com.example.chatdemo.mapper.ConversationMapper;
import com.example.chatdemo.model.Conversation;
import com.example.chatdemo.repository.ConversationRepository;
import com.example.chatdemo.services.ConversationService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConversationServiceImpl implements ConversationService {
    private final ConversationRepository conversationRepository;
    private final ConversationMapper conversationMapper;

    public ConversationServiceImpl(ConversationRepository conversationRepository,
                                   ConversationMapper conversationMapper) {
        this.conversationRepository = conversationRepository;
        this.conversationMapper = conversationMapper;
    }

    @Override
    public ConversationDTO getConversationById(Long id) {
        return conversationRepository.findById(id)
                .map(conversationMapper::toDTO)
                .orElse(null);
    }

    @Override
    public List<ConversationDTO> getAllConversations() {
        return conversationRepository.findAll()
                .stream()
                .map(conversationMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ConversationDTO createConversation(ConversationDTO dto) {
        Conversation conversation = conversationMapper.toEntity(dto);
        Conversation saved = conversationRepository.save(conversation);
        return conversationMapper.toDTO(saved);
    }
}
