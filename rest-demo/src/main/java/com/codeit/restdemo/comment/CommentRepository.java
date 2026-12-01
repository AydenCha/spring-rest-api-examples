package com.codeit.restdemo.comment;

import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class CommentRepository {

    private final Map<Long, Comment> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    // 메모리 저장소에 실습용 댓글 세 개를 미리 넣어 둡니다.
    public CommentRepository() {
        save(1L, "minji", "정리 감사합니다.");
        save(1L, "jihoon", "논문 링크도 있나요?");
        save(2L, "ayden", "409는 언제 쓰나요?");
    }

    public Comment save(Long articleId, String writer, String body) {
        long id = sequence.incrementAndGet();
        Comment comment = new Comment(id, articleId, writer, body, Instant.now());
        store.put(id, comment);
        return comment;
    }

    // 게시글 ID로 걸러 id 순서로 정렬합니다. ConcurrentHashMap은 순서를 보장하지 않으므로 정렬이 필요합니다.
    public List<Comment> findByArticleId(Long articleId) {
        return store.values().stream()
                .filter(c -> c.getArticleId().equals(articleId))
                .sorted(Comparator.comparing(Comment::getId))
                .toList();
    }

    public Optional<Comment> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public void deleteById(Long id) {
        store.remove(id);
    }
}