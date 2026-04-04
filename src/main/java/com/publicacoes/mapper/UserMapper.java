package com.publicacoes.mapper;

import com.publicacoes.domain.User;
import com.publicacoes.dto.request.UserCreateRequest;
import com.publicacoes.dto.request.UserUpdateRequest;
import com.publicacoes.dto.response.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    UserResponse toResponse(User user);

    User toEntity(UserCreateRequest request);

    void updateUserFromRequest(UserUpdateRequest request, @MappingTarget User user);
}
