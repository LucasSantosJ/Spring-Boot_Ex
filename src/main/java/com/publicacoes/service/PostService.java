package com.publicacoes.service;

import com.publicacoes.domain.Post;
import com.publicacoes.dto.request.PostCreateRequest;
import com.publicacoes.dto.request.PostUpdateRequest;
import com.publicacoes.dto.response.PostResponse;
import com.publicacoes.mapper.PostMapper;
import com.publicacoes.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private PostMapper postMapper;

    public PostResponse createPost(PostCreateRequest request) {
        Post post = postMapper.toEntity(request);
        return postMapper.toResponse(postRepository.save(post));
    }

    public PostResponse getPostById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found"));
        return postMapper.toResponse(post);
    }

    public PostResponse updatePost(Long id, PostUpdateRequest request) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found"));
        postMapper.updatePostFromRequest(request, post);
        return postMapper.toResponse(postRepository.save(post));
    }

    public void deletePost(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found"));
        postRepository.delete(post);
    }

    public PostResponse archivePost(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found"));
        post.setArchived(true);
        return postMapper.toResponse(postRepository.save(post));
    }

    public List<PostResponse> getPublicPostsByUserId(Long userId) {
        return postRepository.findByUserIdAndArchivedFalse(userId).stream()
                .map(postMapper::toResponse)
                .collect(Collectors.toList());
    }
}
