package com.codeit.restdemo.comment;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public final class CommentDtos {

    private CommentDtos() {
    }

    // 댓글 작성 요청. 검증 메시지는 응답의 필드 오류 목록에 그대로 들어갑니다.
    @Schema(name = "CommentCreateRequest", description = "댓글 작성 요청")
    public record CreateRequest(
            @Schema(description = "작성자", example = "minji")
            @NotBlank(message = "작성자는 비워 둘 수 없습니다") String writer,

            @Schema(description = "댓글 내용", example = "잘 읽었습니다.")
            @NotBlank(message = "내용은 비워 둘 수 없습니다")
            @Size(max = 500, message = "댓글은 500자를 넘을 수 없습니다") String body) {
    }

    public record CommentResponse(Long id, Long articleId, String writer, String body, Instant createdAt) {

        // 도메인 객체를 응답 DTO로 바꾸는 규칙을 한 곳에 둡니다.
        public static CommentResponse from(Comment c) {
            return new CommentResponse(c.getId(), c.getArticleId(), c.getWriter(), c.getBody(), c.getCreatedAt());
        }
    }
}