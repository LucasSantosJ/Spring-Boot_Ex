package com.publicacoes.commons;

import com.publicacoes.domain.Comment;
import com.publicacoes.domain.Post;
import com.publicacoes.domain.User;
import lombok.Builder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
@Builder
public class CommentUtils {

    public List<Comment> newCommentList(User user, Post publicPost, Post archivedPost) {
        Comment comment1 = Comment.builder().id(1L).user(user).post(publicPost).message("Comment on public post").createdAt(LocalDateTime.now()).build();
        Comment comment2 = Comment.builder().id(2L).user(user).post(archivedPost).message("Comment on archived post").createdAt(LocalDateTime.now()).build();
        return new ArrayList<>(List.of(comment1, comment2));
    }
}
