package com.codeit.restdemo;

import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.restdocs.test.autoconfigure.AutoConfigureRestDocs;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.springframework.restdocs.headers.HeaderDocumentation.headerWithName;
import static org.springframework.restdocs.headers.HeaderDocumentation.responseHeaders;
import static org.springframework.restdocs.mockmvc.MockMvcRestDocumentation.document;
import static org.springframework.restdocs.payload.PayloadDocumentation.fieldWithPath;
import static org.springframework.restdocs.payload.PayloadDocumentation.requestFields;
import static org.springframework.restdocs.payload.PayloadDocumentation.responseFields;
import static org.springframework.restdocs.request.RequestDocumentation.parameterWithName;
import static org.springframework.restdocs.request.RequestDocumentation.pathParameters;
import static org.springframework.restdocs.request.RequestDocumentation.queryParameters;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Spring REST Docs. 테스트가 통과해야 빌드가 이어져 HTML 문서까지 만들어집니다.
 * 결과물: build/generated-snippets/<식별자>/*.adoc
 */
@SpringBootTest
@AutoConfigureMockMvc
// MockMvc 요청과 응답을 기록해 문서 조각(.adoc)으로 만들어 주는 설정입니다.
@AutoConfigureRestDocs          // 기본 출력 경로: build/generated-snippets
class ArticleDocsTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void getArticle() throws Exception {
        mockMvc.perform(get("/api/v1/articles/{id}", 1))
                .andExpect(status().isOk())
                // document("식별자", ...): build/generated-snippets/article-get/ 폴더에 요청, 응답, 필드 설명 조각을 만듭니다.
                .andDo(document("article-get",
                        pathParameters(parameterWithName("id").description("게시글 ID")),
                        responseHeaders(headerWithName("ETag").description("리소스 버전")),
                        // 응답 필드를 하나라도 빠뜨리거나 실제 응답에 없는 필드를 적으면 테스트가 실패합니다. 문서와 실제 API가 어긋나지 않게 막아 줍니다.
                        responseFields(
                                fieldWithPath("id").description("게시글 ID"),
                                fieldWithPath("title").description("제목"),
                                fieldWithPath("content").description("본문"),
                                fieldWithPath("author").description("작성자"),
                                fieldWithPath("createdAt").description("작성 시각"),
                                fieldWithPath("updatedAt").description("수정 시각"))));
    }

    @Test
    void listArticles() throws Exception {
        mockMvc.perform(get("/api/v1/articles").param("page", "0").param("size", "20"))
                .andExpect(status().isOk())
                .andDo(document("article-list",
                        queryParameters(
                                parameterWithName("page").description("0부터 시작하는 페이지 번호"),
                                parameterWithName("size").description("한 페이지 크기")),
                        responseFields(
                                fieldWithPath("items[].id").description("게시글 ID"),
                                fieldWithPath("items[].title").description("제목"),
                                fieldWithPath("items[].author").description("작성자"),
                                fieldWithPath("items[].createdAt").description("작성 시각"),
                                fieldWithPath("page").description("현재 페이지"),
                                fieldWithPath("size").description("페이지 크기"),
                                fieldWithPath("totalElements").description("전체 개수"),
                                fieldWithPath("totalPages").description("전체 페이지 수"))));
    }

    @Test
    void createArticle() throws Exception {
        String body = objectMapper.writeValueAsString(
                Map.of("title", "문서화 예제", "content", "REST Docs로 만든 문서", "author", "ayden"));

        mockMvc.perform(post("/api/v1/articles").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andDo(document("article-create",
                        requestFields(
                                fieldWithPath("title").description("제목 (필수, 100자 이하)"),
                                fieldWithPath("content").description("본문 (필수)"),
                                fieldWithPath("author").description("작성자 (필수)")),
                        responseHeaders(headerWithName("Location").description("생성된 리소스의 URI")),
                        responseFields(
                                fieldWithPath("id").description("게시글 ID"),
                                fieldWithPath("title").description("제목"),
                                fieldWithPath("content").description("본문"),
                                fieldWithPath("author").description("작성자"),
                                fieldWithPath("createdAt").description("작성 시각"),
                                fieldWithPath("updatedAt").description("수정 시각"))));
    }
}