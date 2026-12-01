//package com.danmccarthyportfolio.messages.likes;
//
//import com.danmccarthyportfolio.messages.MessageRepository;
//import io.lettuce.core.api.StatefulRedisConnection;
//import io.lettuce.core.api.sync.RedisCommands;
//import jakarta.inject.Singleton;
//import java.util.UUID;
//
//@Singleton
//public class MessageLikeService {
//
//    private final RedisCommands<String, String> redis;
//    private final MessageRepository repository;
//
//    public MessageLikeService(StatefulRedisConnection<String, String> connection, MessageRepository repository) {
//        this.redis = connection.sync();
//        this.repository = repository;
//    }
//
//    public Long likeMessage(UUID messageId, String clientIp) {
////        String dedupKey = "message:" + messageId + ":liked_by";
////
////        // 1. Check deduplication (1 = added, 0 = already existed)
////        Long isNew = redis.sadd(dedupKey, clientIp);
////        if (isNew == 0) {
////            // Already liked by this IP, return current count
////            String count = redis.hget("messages:likes", messageId.toString());
////            return count != null ? Long.parseLong(count) : 0L;
////        }
////
////        // 2. Increment atomically
////        Long newCount = redis.hincrby("messages:likes", messageId.toString(), 1);
////
////        // 3. Update DB (or queue for background sync)
////        repository.updateLikeCountById(messageId, newCount.intValue());
////
////        return newCount;
//        return 0L;
//    }
//}
