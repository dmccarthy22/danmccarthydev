package com.danmccarthyportfolio.messages;

import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.repository.PageableRepository;

import java.util.UUID;

@JdbcRepository(dialect = Dialect.POSTGRES)
public interface MessageRepository extends PageableRepository<Message, UUID> {

    void updateLikeCountById(UUID id, Integer likeCount);
}
//DATASOURCES_DEFAULT_PASSWORD=postgrespw;DATASOURCES_DEFAULT_URL=jdbc:postgresql://127.0.0.1:55007/danmccarthy;DATASOURCES_DEFAULT_USERNAME=postgres
