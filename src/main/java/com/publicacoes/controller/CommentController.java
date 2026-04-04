package com.publicacoes.controller;

import com.publicacoes.dto.request.CommentCreateRequest;
import com.publicacoes.dto.request.CommentUpdateRequest;
import com.publicacoes.dto.response.CommentResponse;
import com.publicacoes.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping
    public CommentResponse createComment(@RequestBody CommentCreateRequest request) {
        return commentService.createComment(request);
    }

    @PutMapping("/{id}")
    public CommentResponse updateComment(@PathVariable Long id, @RequestBody CommentUpdateRequest request) {
        return commentService.updateComment(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Long id) {
        commentService.deleteComment(id);
        return ResponseEntity.ok().build();
    }
}
