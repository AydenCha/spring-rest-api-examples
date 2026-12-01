package com.codeit.restdemo.article;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.List;

/**
 * 요청, 응답 DTO. 도메인 객체를 그대로 노출하지 않습니다.
 * - 요청 DTO는 검증 애너테이션을 붙이는 자리입니다.
 * - 응답 DTO는 API 계약입니다. 도메인 필드가 바뀌어도 응답을 유지할 수 있습니다.
 */
public final class ArticleDtos {

    private ArticleDtos() {
    }

    @Schema(description = "게시글 생성 요청")
    public record CreateRequest(
            @Schema(description = "제목", example = "REST가 무엇인가")
            @NotBlank(message = "제목은 비워 둘 수 없습니다")
            @Size(max = 100, message = "제목은 100자를 넘을 수 없습니다")
            String title,

            @Schema(description = "본문", example = "Fielding의 논문에서 시작한다.")
            @NotBlank(message = "본문은 비워 둘 수 없습니다")
            String content,

            @Schema(description = "작성자", example = "ayden")
            @NotBlank(message = "작성자는 비워 둘 수 없습니다")
            String author) {
    }

    /** PUT: 전체 교체이므로 모든 필드가 필수입니다. */
    @Schema(description = "게시글 전체 수정 요청 (PUT)")
    public record ReplaceRequest(
            @NotBlank(message = "제목은 비워 둘 수 없습니다") @Size(max = 100) String title,
            @NotBlank(message = "본문은 비워 둘 수 없습니다") String content) {
    }

    /** PATCH: 부분 변경이므로 보낸 필드만 바꿉니다. null은 "바꾸지 않음"입니다. */
    @Schema(description = "게시글 부분 수정 요청 (PATCH)")
    public record PatchRequest(
            @Size(max = 100) String title,
            String content) {
    }

    @Schema(description = "게시글 상세 응답")
    public record ArticleResponse(
            Long id, String title, String content, String author,
            Instant createdAt, Instant updatedAt) {

        public static ArticleResponse from(Article a) {
            return new ArticleResponse(a.getId(), a.getTitle(), a.getContent(), a.getAuthor(),
                    a.getCreatedAt(), a.getUpdatedAt());
        }
    }

    /** 목록에서는 본문을 빼고 요약만 내려 줍니다. */
    @Schema(description = "게시글 요약 응답 (목록용)")
    public record ArticleSummary(Long id, String title, String author, Instant createdAt) {

        public static ArticleSummary from(Article a) {
            return new ArticleSummary(a.getId(), a.getTitle(), a.getAuthor(), a.getCreatedAt());
        }
    }

    /** 목록 응답은 배열 대신 객체로 감쌉니다. 나중에 페이지 정보를 덧붙일 수 있습니다. */
    @Schema(description = "페이지 응답")
    public record PageResponse<T>(List<T> items, int page, int size, long totalElements, int totalPages) {

        public static <T> PageResponse<T> of(List<T> items, int page, int size, long total) {
            int totalPages = size == 0 ? 0 : (int) Math.ceil((double) total / size);
            return new PageResponse<>(items, page, size, total, totalPages);
        }
    }
}