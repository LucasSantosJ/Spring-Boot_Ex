package com.farmacia.mapper;

import com.farmacia.DTO.request.ProducerPostRequestDto;
import com.farmacia.DTO.request.ProducerPutRequestDto;
import com.farmacia.DTO.response.ProducerGetResponseDto;
import com.farmacia.domain.Producer;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface ProducerMapper {
    ProducerMapper INSTANCE = Mappers.getMapper(ProducerMapper.class);

    Producer toProducer(ProducerPostRequestDto postRequestDto);
    Producer toProducer(ProducerPutRequestDto putRequestDto);

    ProducerGetResponseDto toProducerGetResponseDto(Producer getResponseDto);
    List<ProducerGetResponseDto> toProducerGetResposeDto(List<Producer> getProducers);
}
