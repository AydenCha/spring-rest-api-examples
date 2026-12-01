package com.codeit.restdemo.article;

import com.codeit.restdemo.article.ArticleDtos.ArticleResponse;
import com.codeit.restdemo.article.ArticleDtos.ArticleSummary;
import com.codeit.restdemo.article.ArticleDtos.CreateRequest;
import com.codeit.restdemo.article.ArticleDtos.PageResponse;
import com.codeit.restdemo.article.ArticleDtos.PatchRequest;
import com.codeit.restdemo.article.ArticleDtos.ReplaceRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * 게시글 API.
 * - 경로는 명사 복수형, 행위는 HTTP 메서드로 표현합니다. (/articles, /articles/{id})
 * - 식별자는 경로 변수, 조건, 정렬, 페이지는 쿼리 파라미터로 받습니다.
 * - 응답 코드와 헤더는 ResponseEntity로 직접 정합니다.
 */
// @Tag: Swagger UI에서 API를 묶는 그룹 이름입니다.
@Tag(name = "Article", description = "게시글 API")
@RestController
@RequestMapping("/api/v1/articles")
public class ArticleController {

    private final ArticleService service;

    public ArticleController(ArticleService service) {
        this.service = service;
    }

    @Operation(summary = "게시글 목록 조회", description = "작성자 필터와 페이지를 쿼리 파라미터로 받는다.")
    @GetMapping
    public ResponseEntity<PageResponse<ArticleSummary>> list(
            // author는 선택 조건, page와 size는 기본값이 있는 페이지 파라미터입니다. 예: GET /api/v1/articles?author=ayden&page=0&size=20
            @RequestParam(required = false) String author,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        List<ArticleSummary> items = service.list(author, page, size).stream()
                .map(ArticleSummary::from)
                .toList();
        return ResponseEntity.ok(PageResponse.of(items, page, size, service.count(author)));
    }

    @Operation(summary = "게시글 단건 조회")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "조회 성공"),
            @ApiResponse(responseCode = "304", description = "변경 없음 (If-None-Match 일치)"),
            @ApiResponse(responseCode = "404", description = "게시글 없음")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ArticleResponse> get(
            @PathVariable Long id,
            @RequestHeader(value = HttpHeaders.IF_NONE_MATCH, required = false) String ifNoneMatch) {

        Article article = service.get(id);
        // ETag: 자원의 버전 값. 클라이언트가 If-None-Match로 같은 값을 보내면 내용이 바뀌지 않은 것이므로 304로 응답합니다.
        String etag = article.etag();
        if (etag.equals(ifNoneMatch)) {
            // 본문 없이 304만 보냅니다. 대역폭을 아끼는 쉬운 방법입니다.
            return ResponseEntity.status(HttpStatus.NOT_MODIFIED).eTag(etag).build();
        }
        return ResponseEntity.ok().eTag(etag).body(ArticleResponse.from(article));
    }

    @Operation(summary = "게시글 생성")
    @PostMapping
    public ResponseEntity<ArticleResponse> create(@Valid @RequestBody CreateRequest request) {
        Article created = service.create(request);
        // 201 Created 에는 만들어진 리소스의 위치를 Location 헤더로 알려 줍니다.
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(ArticleResponse.from(created));
    }

    @Operation(summary = "게시글 전체 수정 (PUT)", description = "보낸 내용으로 통째로 바꾼다. 모든 필드가 필수다.")
    // PUT은 전체 교체(보내지 않은 필드는 비워짐), PATCH는 보낸 필드만 변경합니다.
    @PutMapping("/{id}")
    public ResponseEntity<ArticleResponse> replace(@PathVariable Long id,
                                                   @Valid @RequestBody ReplaceRequest request) {
        return ResponseEntity.ok(ArticleResponse.from(service.replace(id, request)));
    }

    @Operation(summary = "게시글 부분 수정 (PATCH)", description = "보낸 필드만 바꾼다.")
    @PatchMapping("/{id}")
    public ResponseEntity<ArticleResponse> patch(@PathVariable Long id,
                                                 @Valid @RequestBody PatchRequest request) {
        return ResponseEntity.ok(ArticleResponse.from(service.patch(id, request)));
    }

    @Operation(summary = "게시글 삭제", description = "성공하면 본문 없이 204를 돌려준다.")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        // 삭제 성공은 204 No Content. 응답 본문이 없습니다.
        return ResponseEntity.noContent().build();
    }
}