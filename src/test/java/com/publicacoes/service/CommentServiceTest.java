package com.publicacoes.service;

import com.publicacoes.domain.Comment;
import com.publicacoes.domain.Post;
import com.publicacoes.domain.User;
import com.publicacoes.dto.response.CommentResponse;
import com.publicacoes.mapper.CommentMapper;
import com.publicacoes.repository.CommentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
@DisplayName("Tests for Comment Service")
class CommentServiceTest {

    @InjectMocks
    private CommentService commentService;

    @Mock
    private CommentRepository commentRepository;

    @Mock
    private CommentMapper commentMapper;

    private User user;
    private Post post;
    private Comment comment;
    private CommentResponse commentResponse;

    @BeforeEach
    void setUp() {
        user = User.builder().id(1L).build();
        post = Post.builder().id(1L).user(user).archived(false).build();
        comment = Comment.builder().id(1L).user(user).post(post).message("Test comment").build();
        commentResponse = new CommentResponse();
        commentResponse.setId(1L);
        commentResponse.setMessage("Test comment");
    }

    @Test
    @DisplayName("getCommentsByPostId returns list of CommentResponse when successful")
    void getCommentsByPostId_ReturnsListOfCommentResponse_WhenSuccessful() {
        // Arrange
        given(commentRepository.findByPostId(1L)).willReturn(Collections.singletonList(comment));
        given(commentMapper.toResponse(comment)).willReturn(commentResponse);

        // Act
        List<CommentResponse> comments = commentService.getCommentsByPostId(1L);

        // Assert
        assertThat(comments).isNotNull().isNotEmpty();
        assertThat(comments.getFirst()).isEqualTo(commentResponse);
    }

    @Test
    @DisplayName("getCommentsByUserIdInPublicPosts returns list of CommentResponse when successful")
    void getCommentsByUserIdInPublicPosts_ReturnsListOfCommentResponse_WhenSuccessful() {
        // Arrange
        given(commentRepository.findCommentsByUserIdInPublicPosts(1L)).willReturn(Collections.singletonList(comment));
        given(commentMapper.toResponse(comment)).willReturn(commentResponse);

        // Act
        List<CommentResponse> comments = commentService.getCommentsByUserIdInPublicPosts(1L);

        // Assert
        assertThat(comments).isNotNull().isNotEmpty();
        assertThat(comments.getFirst()).isEqualTo(commentResponse);
    }
}
