package com.example.chatdemo.repository;

import com.example.chatdemo.model.Attachment;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface AttachmentRepository extends MongoRepository<Attachment, String> {
    List<Attachment> findByMessageId(String messageId);
}

