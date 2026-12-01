package com.danmccarthyportfolio.messages;

import io.micronaut.data.model.Page;
import io.micronaut.data.model.Pageable;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.PathVariable;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.Status;

@Controller("/messages")
public class MessagesController {

    private final MessageCommandService commandService;
    private final MessagesService queryService;

    public MessagesController(MessageCommandService commandService, MessagesService queryService) {
        this.commandService = commandService;
        this.queryService = queryService;
    }

    @Post
    @Status(HttpStatus.CREATED)
    public HttpResponse<Message> postMessage(@Body PostMessageCommand command) {
        Message created = commandService.createMessage(command);
        return HttpResponse.created(created);
    }

    @Get("/{id}")
    public HttpResponse<Message> getMessage(@PathVariable("id") String id) {
        return queryService.getMessage(id)
                .map(HttpResponse::ok)
                .orElseGet(HttpResponse::notFound);
    }

    @Get
    public HttpResponse<Page<Message>> getMessages(Pageable pageable) {
        return HttpResponse.ok(queryService.getMessages(pageable));
    }
}
