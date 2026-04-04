package com.publicacoes.service;

import com.publicacoes.domain.Comment;
import com.publicacoes.dto.request.CommentCreateRequest;
import com.publicacoes.dto.request.CommentUpdateRequest;
import com.publicacoes.dto.response.CommentResponse;
import com.publicacoes.mapper.CommentMapper;
import com.publicacoes.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CommentService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private CommentMapper commentMapper;

    public CommentResponse createComment(CommentCreateRequest request) {
        Comment comment = commentMapper.toEntity(request);
        return commentMapper.toResponse(commentRepository.save(comment));
    }

    public CommentResponse updateComment(Long id, CommentUpdateRequest request) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Comment not found"));
        commentMapper.updateCommentFromRequest(request, comment);
        return commentMapper.toResponse(commentRepository.save(comment));
    }

    public void deleteComment(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Comment not found"));
        commentRepository.delete(comment);
    }

    public List<CommentResponse> getCommentsByPostId(Long postId) {
        return commentRepository.findByPostId(postId).stream()
                .map(commentMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<CommentResponse> getCommentsByUserIdInPublicPosts(Long userId) {
        return commentRepository.findCommentsByUserIdInPublicPosts(userId).stream()
                .map(commentMapper::toResponse)
                .collect(Collectors.toList());
    }
}
