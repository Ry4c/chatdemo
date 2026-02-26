package com.example.chatdemo.repository;

import com.example.chatdemo.model.Message;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface MessageRepository extends MongoRepository<Message, String> {
    List<Message> findByConversationId(Long conversationId);
    List<Message> findBySenderId(Long senderId);
}
