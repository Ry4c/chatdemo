package com.example.chatdemo.services.impl;

import com.example.chatdemo.DTO.MessageDTO;
import com.example.chatdemo.mapper.MessageMapper;
import com.example.chatdemo.model.Message;
import com.example.chatdemo.repository.MessageRepository;
import com.example.chatdemo.services.MessageService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MessageServiceImpl implements MessageService {
    private final MessageRepository messageRepository;
    private final MessageMapper messageMapper;

    public MessageServiceImpl(MessageRepository messageRepository,
                              MessageMapper messageMapper) {
        this.messageRepository = messageRepository;
        this.messageMapper = messageMapper;
    }

    @Override
    public MessageDTO sendMessage(MessageDTO messageDTO) {
        Message message = messageMapper.toEntity(messageDTO);
        Message saved = messageRepository.save(message);
        return messageMapper.toDTO(saved);
    }

    @Override
    public List<MessageDTO> getMessagesByConversation(Long conversationId) {
        return messageRepository.findByConversationId(conversationId)
                .stream()
                .map(messageMapper::toDTO)
                .collect(Collectors.toList());
    }
}

