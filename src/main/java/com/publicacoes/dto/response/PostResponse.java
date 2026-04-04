package com.publicacoes.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PostResponse {
    private Long id;
    private Long userId;
    private String text;
    private boolean archived;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
