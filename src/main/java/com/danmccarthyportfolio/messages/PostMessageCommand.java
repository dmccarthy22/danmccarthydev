package com.danmccarthyportfolio.messages;

import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public class PostMessageCommand {
    private String message;
    private String author;

    public PostMessageCommand() {
    }

    public PostMessageCommand(String message, String author) {
        this.message = message;
        this.author = author;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}
