package com.publicacoes.controller;

import com.publicacoes.dto.request.UserCreateRequest;
import com.publicacoes.dto.request.UserUpdateRequest;
import com.publicacoes.dto.response.CommentResponse;
import com.publicacoes.dto.response.PostResponse;
import com.publicacoes.dto.response.UserResponse;
import com.publicacoes.service.CommentService;
import com.publicacoes.service.PostService;
import com.publicacoes.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private PostService postService;

    @Autowired
    private CommentService commentService;

    @PostMapping
    public UserResponse createUser(@RequestBody UserCreateRequest request) {
        return userService.createUser(request);
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public UserResponse updateUser(@PathVariable Long id, @RequestBody UserUpdateRequest request) {
        return userService.updateUser(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/posts")
    public List<PostResponse> getPublicPostsByUserId(@PathVariable Long id) {
        return postService.getPublicPostsByUserId(id);
    }

    @GetMapping("/{id}/comments")
    public List<CommentResponse> getCommentsByUserIdInPublicPosts(@PathVariable Long id) {
        return commentService.getCommentsByUserIdInPublicPosts(id);
    }
}
