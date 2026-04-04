package com.publicacoes.repository;

import com.publicacoes.commons.CommentUtils;
import com.publicacoes.commons.PostUtils;
import com.publicacoes.commons.UserUtils;
import com.publicacoes.domain.Comment;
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
@DisplayName("Tests for Comment Repository (In-Memory)")
class CommentRepositoryTest {

    @InjectMocks
    private CommentRepository commentRepository;

    @Mock
    private CommentData commentData;

    @InjectMocks
    private CommentUtils commentUtils;
    @InjectMocks
    private PostUtils postUtils;
    @InjectMocks
    private UserUtils userUtils;

    private List<Comment> commentList;
    private User user;
    private Post publicPost;
    private Post archivedPost;

    @BeforeEach
    void init() {
        user = userUtils.newUserList().getFirst();
        List<Post> posts = postUtils.newPostList(user);
        publicPost = posts.stream().filter(p -> !p.isArchived()).findFirst().orElseThrow();
        archivedPost = posts.stream().filter(Post::isArchived).findFirst().orElseThrow();
        commentList = commentUtils.newCommentList(user, publicPost, archivedPost);
    }

    @Test
    @DisplayName("findCommentsByUserIdInPublicPosts returns only comments in public posts")
    @Order(1)
    void findCommentsByUserIdInPublicPosts_ReturnsOnlyCommentsInPublicPosts_WhenSuccessful() {
        // Arrange
        BDDMockito.when(commentData.getComments()).thenReturn(commentList);
        List<Comment> expectedComments = commentList.stream()
                .filter(c -> !c.getPost().isArchived())
                .collect(Collectors.toList());


        List<Comment> comments = commentRepository.findCommentsByUserIdInPublicPosts(user.getId());

        assertThat(comments).isNotNull().hasSameElementsAs(expectedComments);
    }
}
