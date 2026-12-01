package com.codeit.restdemo;

import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * API의 계약(상태 코드, 헤더, 응답 모양)을 테스트로 고정합니다.
 * 교안의 '응답이 이렇게 나온다'는 설명은 이 테스트가 지킵니다.
 */
@SpringBootTest
@AutoConfigureMockMvc
class ArticleApiTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    @DisplayName("목록 조회는 200과 페이지 정보를 돌려준다")
    void list() throws Exception {
        mockMvc.perform(get("/api/v1/articles").param("page", "0").param("size", "2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.items.length()").value(2))
                .andExpect(jsonPath("$.page").value(0))
                .andExpect(jsonPath("$.totalElements").value(3));
    }

    @Test
    @DisplayName("생성은 201과 Location 헤더를 돌려준다")
    // 생성 API의 약속: 201 상태, Location 헤더, 생성된 본문.
    void create() throws Exception {
        String body = objectMapper.writeValueAsString(
                Map.of("title", "새 글", "content", "내용", "author", "ayden"));

        mockMvc.perform(post("/api/v1/articles").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.title").value("새 글"));
    }

    @Test
    @DisplayName("검증에 실패하면 400과 필드별 메시지를 돌려준다")
    void validation() throws Exception {
        String body = objectMapper.writeValueAsString(
                Map.of("title", "", "content", "내용", "author", "ayden"));

        mockMvc.perform(post("/api/v1/articles").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
                .andExpect(jsonPath("$.errors[0].field").value("title"));
    }

    @Test
    @DisplayName("없는 게시글은 404와 에러 코드를 돌려준다")
    void notFound() throws Exception {
        mockMvc.perform(get("/api/v1/articles/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("RESOURCE_NOT_FOUND"));
    }

    @Test
    @DisplayName("PATCH는 보낸 필드만 바꾼다")
    void patchOnlyGivenField() throws Exception {
        String body = objectMapper.writeValueAsString(Map.of("title", "제목만 수정"));

        mockMvc.perform(patch("/api/v1/articles/1").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("제목만 수정"))
                .andExpect(jsonPath("$.content").value("Fielding의 논문에서 시작한다."));
    }

    @Test
    @DisplayName("삭제는 204, 본문이 없다")
    void deleteArticle() throws Exception {
        mockMvc.perform(delete("/api/v1/articles/3"))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("ETag가 같으면 304를 돌려준다")
    // 첫 요청에서 받은 ETag를 If-None-Match로 보내면 304가 와야 합니다.
    void notModified() throws Exception {
        String etag = mockMvc.perform(get("/api/v1/articles/2"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getHeader("ETag");

        mockMvc.perform(get("/api/v1/articles/2").header("If-None-Match", etag))
                .andExpect(status().isNotModified());
    }

    @Test
    @DisplayName("v2 응답에는 _links가 들어 있다")
    // v2 응답에는 다음에 할 수 있는 행동의 링크(_links)가 들어 있습니다.
    void hateoas() throws Exception {
        mockMvc.perform(get("/api/v2/articles/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$._links.self.href").exists())
                .andExpect(jsonPath("$._links.comments.href").exists());
    }
}