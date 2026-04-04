package com.publicacoes.dto.request;

import lombok.Data;

@Data
public class PostCreateRequest {
    private Long userId;
    private String text;
}
