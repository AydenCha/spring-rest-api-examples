package com.example.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/posts")
public class PostController {

    @Operation(summary = "게시글 작성")
    @ApiResponse(responseCode = "201", description = "작성 성공")
    @PostMapping
    public ResponseEntity<PostResponse> create(@RequestBody PostRequest request) {
        return ResponseEntity.status(201).body(new PostResponse(1L, request.title(), request.content()));
    }

    @Operation(summary = "게시글 조회")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "조회 성공",
            content = @Content(mediaType = "application/json",
                schema = @Schema(implementation = PostResponse.class),
                examples = @ExampleObject(value = "{\"id\": 1, \"title\": \"테스트\", \"content\": \"본문\"}"))),
        @ApiResponse(responseCode = "404", description = "존재하지 않는 게시글",
            content = @Content(mediaType = "application/json",
                examples = @ExampleObject(value = "{\"message\": \"Post not found\"}")))
    })
    @GetMapping("/{id}")
    public PostResponse getPost(@PathVariable Long id) {
        return new PostResponse(id, "테스트", "본문");
    }
}
