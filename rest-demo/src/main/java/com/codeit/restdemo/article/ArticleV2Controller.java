package com.codeit.restdemo.article;

import com.codeit.restdemo.article.ArticleDtos.ArticleResponse;
import com.codeit.restdemo.comment.CommentController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

/**
 * 버전 2. 두 가지를 한 곳에서 보여 줍니다.
 * 1) URI 버전 관리: /api/v2/articles/{id} — v1은 그대로 두고 새 경로를 추가합니다.
 * 2) HATEOAS 기본 적용: 응답에 다음에 할 수 있는 일의 링크(_links)를 함께 담습니다.
 * 헤더 기반 버전 관리 예시는 아래 getByHeader에 있습니다.
 */
@Tag(name = "Article v2", description = "게시글 API 버전 2 (링크 포함)")
@RestController
public class ArticleV2Controller {

    private final ArticleService service;

    public ArticleV2Controller(ArticleService service) {
        this.service = service;
    }

    @Operation(summary = "게시글 단건 조회 (링크 포함)")
    @GetMapping("/api/v2/articles/{id}")
    public ResponseEntity<EntityModel<ArticleResponse>> get(@PathVariable Long id) {
        Article article = service.get(id);
        EntityModel<ArticleResponse> model = EntityModel.of(ArticleResponse.from(article));

        // 자기 자신
        model.add(linkTo(methodOn(ArticleV2Controller.class).get(id)).withSelfRel());
        // 목록으로 돌아가기
        model.add(linkTo(methodOn(ArticleController.class).list(null, 0, 20)).withRel("articles"));
        // 이 게시글의 댓글
        model.add(linkTo(methodOn(CommentController.class).list(id)).withRel("comments"));
        // 삭제: v1의 DELETE /api/v1/articles/{id}를 가리킵니다. 링크에는 주소만 담기고, 메서드는 API 규칙(DELETE)을 따릅니다.
        model.add(linkTo(methodOn(ArticleController.class).delete(id)).withRel("delete"));

        return ResponseEntity.ok(model);
    }

    /**
     * 헤더 기반 버전 관리: 같은 경로 /api/articles/{id} 라도 X-API-VERSION 값에 따라 다른 메서드가 매핑됩니다.
     * headers 속성에 값을 적으면 그 헤더가 있는 요청만 이 메서드로 옵니다.
     */
    @Operation(summary = "헤더 기반 버전 예시", description = "X-API-VERSION: 2 헤더가 있을 때만 동작한다.")
    @GetMapping(value = "/api/articles/{id}", headers = "X-API-VERSION=2")
    public ResponseEntity<EntityModel<ArticleResponse>> getByHeader(@PathVariable Long id) {
        EntityModel<ArticleResponse> model = EntityModel.of(ArticleResponse.from(service.get(id)));
        model.add(linkTo(methodOn(ArticleV2Controller.class).getByHeader(id)).withSelfRel());
        return ResponseEntity.ok(model);
    }

    /** X-API-VERSION 헤더가 없거나 값이 2가 아니면 버전 1로 취급합니다. */
    @Operation(summary = "헤더 기반 버전 예시 (기본값 v1)")
    @GetMapping("/api/articles/{id}")
    public ResponseEntity<ArticleResponse> getByHeaderDefault(@PathVariable Long id) {
        return ResponseEntity.ok(ArticleResponse.from(service.get(id)));
    }
}