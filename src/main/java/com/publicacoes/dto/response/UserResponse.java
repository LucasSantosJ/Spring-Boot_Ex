package com.publicacoes.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserResponse {
    private Long id;
    private String username;
    private String name;
    private String email;
    private String biography;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
