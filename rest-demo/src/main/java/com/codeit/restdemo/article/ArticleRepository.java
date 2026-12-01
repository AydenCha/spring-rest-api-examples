package com.codeit.restdemo.article;

import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 메모리 저장소. 이 토픽의 관심사는 HTTP 계층이므로 DB 대신 Map을 씁니다.
 * (JPA로 바꿔도 컨트롤러 코드는 그대로여야 한다는 것이 계층 분리의 이점이다.)
 */
@Repository
public class ArticleRepository {

    private final Map<Long, Article> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public ArticleRepository() {
        save("REST가 무엇인가", "Fielding의 논문에서 시작한다.", "ayden");
        save("HTTP 상태 코드 정리", "200, 201, 204, 400, 404, 409를 먼저 외운다.", "minji");
        save("PUT과 PATCH의 차이", "전체 교체와 부분 변경.", "ayden");
    }

    public Article save(String title, String content, String author) {
        long id = sequence.incrementAndGet();
        Article article = new Article(id, title, content, author, Instant.now());
        store.put(id, article);
        return article;
    }

    public Optional<Article> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    /** 작성자 필터와 페이지는 목록 조회의 조건이므로 쿼리 파라미터로 받습니다. */
    public List<Article> findAll(String author, int page, int size) {
        return store.values().stream()
                .filter(a -> author == null || a.getAuthor().equals(author))
                .sorted(Comparator.comparing(Article::getId))
                .skip((long) page * size)
                .limit(size)
                .toList();
    }

    public long count(String author) {
        return store.values().stream().filter(a -> author == null || a.getAuthor().equals(author)).count();
    }

    public boolean existsById(Long id) {
        return store.containsKey(id);
    }

    public void deleteById(Long id) {
        store.remove(id);
    }
}