package com.codeit.restdemo.article;

import java.time.Instant;

/**
 * 게시글. DB 대신 메모리 저장소를 쓰는 예제라 엔티티 애너테이션은 없습니다.
 */
public class Article {

    private final Long id;
    private String title;
    private String content;
    private final String author;
    private final Instant createdAt;
    private Instant updatedAt;
    private long version;          // 수정할 때마다 증가. ETag 계산에 씁니다.

    public Article(Long id, String title, String content, String author, Instant createdAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.author = author;
        this.createdAt = createdAt;
        this.updatedAt = createdAt;
        this.version = 1;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getAuthor() { return author; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public long getVersion() { return version; }

    /** PUT: 전체 교체 */
    public void replace(String title, String content, Instant now) {
        this.title = title;
        this.content = content;
        touch(now);
    }

    /** PATCH: 넘어온 필드만 변경 */
    public void patch(String title, String content, Instant now) {
        if (title != null) this.title = title;
        if (content != null) this.content = content;
        touch(now);
    }

    private void touch(Instant now) {
        this.updatedAt = now;
        this.version++;
    }

    /** 내용이 바뀌면 값이 바뀌는 문자열. If-None-Match 비교에 씁니다. */
    public String etag() {
        return "\"article-" + id + "-v" + version + "\"";
    }
}