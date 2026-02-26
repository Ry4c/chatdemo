package com.example.chatdemo.services;

import com.example.chatdemo.DTO.MessageDTO;

import java.util.List;

public interface MessageService {
    MessageDTO sendMessage(MessageDTO messageDTO);
    List<MessageDTO> getMessagesByConversation(Long conversationId);
}

