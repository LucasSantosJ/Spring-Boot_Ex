package com.publicacoes.commons;

import com.publicacoes.domain.Post;
import com.publicacoes.domain.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class PostUtils {

    public List<Post> newPostList(User user) {
        Post post1 = Post.builder().id(1L).user(user).text("First post").archived(false).createdAt(LocalDateTime.now()).build();
        Post post2 = Post.builder().id(2L).user(user).text("Second post").archived(true).createdAt(LocalDateTime.now()).build();
        return new ArrayList<>(List.of(post1, post2));
    }
}
