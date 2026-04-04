package com.publicacoes.mapper;

import com.publicacoes.domain.Post;
import com.publicacoes.dto.request.PostCreateRequest;
import com.publicacoes.dto.request.PostUpdateRequest;
import com.publicacoes.dto.response.PostResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface PostMapper {

    PostMapper INSTANCE = Mappers.getMapper(PostMapper.class);

    @Mapping(source = "user.id", target = "userId")
    PostResponse toResponse(Post post);

    @Mapping(source = "userId", target = "user.id")
    Post toEntity(PostCreateRequest request);

    void updatePostFromRequest(PostUpdateRequest request, @MappingTarget Post post);
}
