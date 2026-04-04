package com.publicacoes.dto.request;

import lombok.Data;

@Data
public class UserUpdateRequest {
    private String username;
    private String name;
    private String email;
    private String biography;
}
