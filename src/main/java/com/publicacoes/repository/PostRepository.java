package com.publicacoes.repository;

import com.publicacoes.domain.Post;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class PostRepository {

    @Autowired
    private PostData postData;

    public List<Post> findAll() {
        return postData.getPosts();
    }

    public Optional<Post> findById(Long id) {
        return postData.getPosts().stream()
                .filter(post -> post.getId().equals(id))
                .findFirst();
    }

    public Post save(Post post) {
        if (post.getId() == null) {
            post.setId(postData.getSequence().getAndIncrement());
            postData.getPosts().add(post);
        } else {
            postData.getPosts().removeIf(p -> p.getId().equals(post.getId()));
            postData.getPosts().add(post);
        }
        return post;
    }

    public void delete(Post post) {
        postData.getPosts().removeIf(p -> p.getId().equals(post.getId()));
    }

    public List<Post> findByUserIdAndArchivedFalse(Long userId) {
        return postData.getPosts().stream()
                .filter(post -> post.getUser().getId().equals(userId) && !post.isArchived())
                .collect(Collectors.toList());
    }
}
