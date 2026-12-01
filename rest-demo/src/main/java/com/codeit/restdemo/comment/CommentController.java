package com.codeit.restdemo.comment;

import com.codeit.restdemo.article.ArticleService;
import com.codeit.restdemo.comment.CommentDtos.CommentResponse;
import com.codeit.restdemo.comment.CommentDtos.CreateRequest;
import com.codeit.restdemo.common.ErrorResponse;
import com.codeit.restdemo.common.ResourceNotFoundException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * 댓글 API.
 * - 댓글은 게시글에 속하므로 목록, 생성은 중첩 URI를 씁니다: /articles/{articleId}/comments
 * - 댓글 하나를 지우는 일은 게시글을 몰라도 되므로 독립 URI를 함께 둡니다: /comments/{id}
 * 두 방식을 섞어 쓰는 것이 실무에서 흔히 쓰는 절충입니다.
 */
@Tag(name = "Comment", description = "댓글 API")
@RestController
@RequestMapping("/api/v1")
public class CommentController {

    private final CommentRepository repository;
    private final ArticleService articleService;

    public CommentController(CommentRepository repository, ArticleService articleService) {
        this.repository = repository;
        this.articleService = articleService;
    }

    @Operation(summary = "게시글의 댓글 목록", description = "게시글에 속한 자원이므로 중첩 URI를 쓴다.")
    @GetMapping("/articles/{articleId}/comments")
    public ResponseEntity<List<CommentResponse>> list(@PathVariable Long articleId) {
        articleService.get(articleId);   // 없는 게시글이면 404
        return ResponseEntity.ok(repository.findByArticleId(articleId).stream()
                .map(CommentResponse::from)
                .toList());
    }

    @Operation(summary = "댓글 작성")
    @ApiResponse(responseCode = "201", description = "작성 성공")
    @PostMapping("/articles/{articleId}/comments")
    public ResponseEntity<CommentResponse> create(@PathVariable Long articleId,
                                                  @Valid @RequestBody CreateRequest request) {
        articleService.get(articleId);
        Comment created = repository.save(articleId, request.writer(), request.body());
        // 만들어진 댓글의 위치는 독립 URI로 알려 줍니다.
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/api/v1/comments/{id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(CommentResponse.from(created));
    }

    @Operation(summary = "댓글 단건 조회", description = "댓글 자체로 식별되므로 게시글 경로가 필요 없다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "조회 성공"),
            @ApiResponse(responseCode = "404", description = "댓글 없음",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    @GetMapping("/comments/{id}")
    public ResponseEntity<CommentResponse> get(@PathVariable Long id) {
        Comment comment = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("comment", id));
        return ResponseEntity.ok(CommentResponse.from(comment));
    }

    @Operation(summary = "댓글 삭제")
    @DeleteMapping("/comments/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("comment", id));
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}