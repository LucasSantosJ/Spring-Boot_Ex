package com.publicacoes.repository;

import com.publicacoes.domain.Post;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Component
@Getter
public class PostData {
    private final List<Post> posts = new ArrayList<>();
    private final AtomicLong sequence = new AtomicLong(1);
}
