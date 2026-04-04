package com.publicacoes.service;

import com.publicacoes.domain.Post;
import com.publicacoes.domain.User;
import com.publicacoes.dto.response.PostResponse;
import com.publicacoes.mapper.PostMapper;
import com.publicacoes.repository.PostRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
@DisplayName("Tests for Post Service")
class PostServiceTest {

    @InjectMocks
    private PostService postService;

    @Mock
    private PostRepository postRepository;

    @Mock
    private PostMapper postMapper;

    private User user;
    private Post post;
    private PostResponse postResponse;

    @BeforeEach
    void setUp() {
        user = User.builder().id(1L).build();
        post = Post.builder().id(1L).user(user).text("Test Post").archived(false).build();
        postResponse = new PostResponse();
        postResponse.setId(1L);
        postResponse.setText("Test Post");
    }

    @Test
    @DisplayName("getPublicPostsByUserId returns list of PostResponse when successful")
    void getPublicPostsByUserId_ReturnsListOfPostResponse_WhenSuccessful() {
        // Arrange
        given(postRepository.findByUserIdAndArchivedFalse(1L)).willReturn(Collections.singletonList(post));
        given(postMapper.toResponse(post)).willReturn(postResponse);

        // Act
        List<PostResponse> posts = postService.getPublicPostsByUserId(1L);

        // Assert
        assertThat(posts).isNotNull().isNotEmpty();
        assertThat(posts.getFirst()).isEqualTo(postResponse);
    }

    @Test
    @DisplayName("archivePost archives a post when successful")
    void archivePost_ArchivesPost_WhenSuccessful() {
        // Arrange
        given(postRepository.findById(1L)).willReturn(Optional.of(post));
        given(postRepository.save(post)).willReturn(post);
        given(postMapper.toResponse(post)).willReturn(postResponse);

        // Act
        postService.archivePost(1L);

        // Assert
        assertThat(post.isArchived()).isTrue();
    }
}
