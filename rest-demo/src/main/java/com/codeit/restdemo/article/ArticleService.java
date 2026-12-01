package com.codeit.restdemo.article;

import com.codeit.restdemo.article.ArticleDtos.CreateRequest;
import com.codeit.restdemo.article.ArticleDtos.PatchRequest;
import com.codeit.restdemo.article.ArticleDtos.ReplaceRequest;
import com.codeit.restdemo.common.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class ArticleService {

    private final ArticleRepository repository;

    public ArticleService(ArticleRepository repository) {
        this.repository = repository;
    }

    // 없으면 ResourceNotFoundException. 전역 예외 처리기가 404 응답으로 바꿉니다.
    public Article get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("article", id));
    }

    public List<Article> list(String author, int page, int size) {
        return repository.findAll(author, page, size);
    }

    public long count(String author) {
        return repository.count(author);
    }

    public Article create(CreateRequest request) {
        return repository.save(request.title(), request.content(), request.author());
    }

    // PUT: 제목과 내용을 모두 바꿉니다. 수정 시각도 함께 갱신해 ETag가 바뀌게 합니다.
    public Article replace(Long id, ReplaceRequest request) {
        Article article = get(id);
        article.replace(request.title(), request.content(), Instant.now());
        return article;
    }

    // PATCH: 요청에 있는 필드만 바꿉니다(null인 필드는 그대로 둡니다).
    public Article patch(Long id, PatchRequest request) {
        Article article = get(id);
        article.patch(request.title(), request.content(), Instant.now());
        return article;
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("article", id);
        }
        repository.deleteById(id);
    }
}