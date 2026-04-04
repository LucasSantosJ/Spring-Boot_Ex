package com.publicacoes.controller;

import com.publicacoes.dto.request.PostCreateRequest;
import com.publicacoes.dto.request.PostUpdateRequest;
import com.publicacoes.dto.response.CommentResponse;
import com.publicacoes.dto.response.PostResponse;
import com.publicacoes.service.CommentService;
import com.publicacoes.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    @Autowired
    private PostService postService;

    @Autowired
    private CommentService commentService;

    @PostMapping
    public PostResponse createPost(@RequestBody PostCreateRequest request) {
        return postService.createPost(request);
    }

    @GetMapping("/{id}")
    public PostResponse getPostById(@PathVariable Long id) {
        return postService.getPostById(id);
    }

    @PutMapping("/{id}")
    public PostResponse updatePost(@PathVariable Long id, @RequestBody PostUpdateRequest request) {
        return postService.updatePost(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/{id}/archive")
    public PostResponse archivePost(@PathVariable Long id) {
        return postService.archivePost(id);
    }

    @GetMapping("/{id}/comments")
    public List<CommentResponse> getCommentsByPostId(@PathVariable Long id) {
        return commentService.getCommentsByPostId(id);
    }
}
