package com.publicacoes.mapper;

import com.publicacoes.domain.Comment;
import com.publicacoes.dto.request.CommentCreateRequest;
import com.publicacoes.dto.request.CommentUpdateRequest;
import com.publicacoes.dto.response.CommentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CommentMapper {

    CommentMapper INSTANCE = Mappers.getMapper(CommentMapper.class);

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "post.id", target = "postId")
    CommentResponse toResponse(Comment comment);

    @Mapping(source = "userId", target = "user.id")
    @Mapping(source = "postId", target = "post.id")
    Comment toEntity(CommentCreateRequest request);

    void updateCommentFromRequest(CommentUpdateRequest request, @MappingTarget Comment comment);
}
