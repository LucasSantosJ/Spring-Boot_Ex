package com.publicacoes.repository;

import com.publicacoes.domain.Comment;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Component
@Getter
public class CommentData {
    private final List<Comment> comments = new ArrayList<>();
    private final AtomicLong sequence = new AtomicLong(1);
}
