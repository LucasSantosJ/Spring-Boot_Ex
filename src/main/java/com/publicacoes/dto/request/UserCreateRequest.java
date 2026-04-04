package com.publicacoes.dto.request;

import lombok.Data;

@Data
public class UserCreateRequest {
    private String username;
    private String name;
    private String email;
    private String password;
    private String biography;
}
