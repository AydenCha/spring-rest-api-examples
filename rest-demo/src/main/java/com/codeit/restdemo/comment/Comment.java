package com.codeit.restdemo.comment;

import java.time.Instant;

public class Comment {

    private final Long id;
    // 댓글이 달린 게시글의 ID. /api/v1/articles/{id}/comments 처럼 하위 자원 경로로 조회합니다.
    private final Long articleId;
    private final String writer;
    private final String body;
    private final Instant createdAt;

    public Comment(Long id, Long articleId, String writer, String body, Instant createdAt) {
        this.id = id;
        this.articleId = articleId;
        this.writer = writer;
        this.body = body;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public Long getArticleId() { return articleId; }
    public String getWriter() { return writer; }
    public String getBody() { return body; }
    public Instant getCreatedAt() { return createdAt; }
}