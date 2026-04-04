package com.publicacoes.repository;

import com.publicacoes.domain.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class CommentRepository {

    @Autowired
    private CommentData commentData;

    public List<Comment> findAll() {
        return commentData.getComments();
    }

    public Optional<Comment> findById(Long id) {
        return commentData.getComments().stream()
                .filter(comment -> comment.getId().equals(id))
                .findFirst();
    }

    public Comment save(Comment comment) {
        if (comment.getId() == null) {
            comment.setId(commentData.getSequence().getAndIncrement());
            commentData.getComments().add(comment);
        } else {
            commentData.getComments().removeIf(c -> c.getId().equals(comment.getId()));
            commentData.getComments().add(comment);
        }
        return comment;
    }

    public void delete(Comment comment) {
        commentData.getComments().removeIf(c -> c.getId().equals(comment.getId()));
    }

    public List<Comment> findByPostId(Long postId) {
        return commentData.getComments().stream()
                .filter(comment -> comment.getPost().getId().equals(postId))
                .collect(Collectors.toList());
    }

    public List<Comment> findCommentsByUserIdInPublicPosts(Long userId) {
        return commentData.getComments().stream()
                .filter(comment -> comment.getUser().getId().equals(userId) && !comment.getPost().isArchived())
                .collect(Collectors.toList());
    }
}
