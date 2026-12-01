package com.danmccarthyportfolio.messages;

import jakarta.inject.Singleton;

import java.time.Instant;
import java.util.UUID;

@Singleton
public class MessageCommandService {

    private final MessageRepository messageRepository;

    public MessageCommandService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public Message createMessage(PostMessageCommand command) {
        Message message = new Message();
        message.setId(UUID.randomUUID());
        message.setMessage(command.getMessage());
        message.setAuthor(command.getAuthor());
        message.setLikeCount(0);
        message.setTimestamp(Instant.now());

        return messageRepository.save(message);
    }
}
