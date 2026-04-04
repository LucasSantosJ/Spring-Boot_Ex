package com.publicacoes.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CommentResponse {
    private Long id;
    private Long userId;
    private Long postId;
    private String message;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
