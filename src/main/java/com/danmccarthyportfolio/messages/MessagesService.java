package com.danmccarthyportfolio.messages;

import io.micronaut.data.model.Page;
import io.micronaut.data.model.Pageable;
import jakarta.inject.Singleton;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Singleton
public class MessagesService {

    private final MessageRepository messageRepository;

    public MessagesService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public Optional<Message> getMessage(String messageId) {
        try {
            UUID id = UUID.fromString(messageId);
            return messageRepository.findById(id);
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }

    public Page<Message> getMessages(Pageable pageable) {
        return messageRepository.findAll(pageable);
    }
}
