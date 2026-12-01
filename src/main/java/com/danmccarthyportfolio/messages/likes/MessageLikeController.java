//package com.danmccarthyportfolio.messages.likes;
//
//import io.micronaut.http.HttpRequest;
//import io.micronaut.http.HttpResponse;
//import io.micronaut.http.annotation.Controller;
//import io.micronaut.http.annotation.PathVariable;
//import io.micronaut.http.annotation.Post;
//
//import java.util.UUID;
//
//@Controller("/messages")
//public class MessageLikeController {
//
//    private final MessageLikeService messageLikeService;
//
//    public MessageLikeController(MessageLikeService messageLikeService) {
//        this.messageLikeService = messageLikeService;
//    }
//
//    @Post("/{messageId}/like")
//    public HttpResponse<Long> like(@PathVariable UUID messageId, HttpRequest<?> request) {
//        // Read client IP: prefer X-Forwarded-For if behind a proxy/load balancer, otherwise fallback to socket
//        String clientIp = request.getHeaders().get("X-Forwarded-For");
//        if (clientIp != null && !clientIp.isBlank()) {
//            clientIp = clientIp.split(",")[0].trim();
//        } else {
//            request.getRemoteAddress();
//            clientIp = request.getRemoteAddress().getHostString();
//        }
//
//        Long likes = messageLikeService.likeMessage(messageId, clientIp);
//        return HttpResponse.ok(likes);
//    }
//}
