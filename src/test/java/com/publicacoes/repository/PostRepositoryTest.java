package com.publicacoes.repository;

import com.publicacoes.commons.PostUtils;
import com.publicacoes.commons.UserUtils;
import com.publicacoes.domain.Post;
import com.publicacoes.domain.User;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Tests for Post Repository (In-Memory)")
class PostRepositoryTest {

    @InjectMocks
    private PostRepository postRepository;

    @Mock
    private PostData postData;

    @InjectMocks
    private PostUtils postUtils;

    @InjectMocks
    private UserUtils userUtils;

    private List<Post> postList;
    private User user;

    @BeforeEach
    void init() {
        user = userUtils.newUserList().getFirst();
        postList = postUtils.newPostList(user);
    }

    @Test
    @DisplayName("findByUserIdAndArchivedFalse returns only public posts")
    @Order(1)
    void findByUserIdAndArchivedFalse_ReturnsOnlyPublicPosts_WhenSuccessful() {
        // Arrange
        BDDMockito.when(postData.getPosts()).thenReturn(postList);
        List<Post> expectedPublicPosts = postList.stream().filter(p -> !p.isArchived()).collect(Collectors.toList());

        // Act
        List<Post> publicPosts = postRepository.findByUserIdAndArchivedFalse(user.getId());

        // Assert
        assertThat(publicPosts).isNotNull().hasSameElementsAs(expectedPublicPosts);
    }
}
