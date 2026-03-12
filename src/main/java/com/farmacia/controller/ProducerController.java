package com.farmacia.controller;
import com.farmacia.DTO.request.ProducerPostRequestDto;
import com.farmacia.DTO.request.ProducerPutRequestDto;
import com.farmacia.DTO.response.ProducerGetResponseDto;
import com.farmacia.mapper.ProducerMapper;
import com.farmacia.service.Producerservice;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/com/producers")
public class ProducerController {
    private static final ProducerMapper MAPPER = ProducerMapper.INSTANCE;
    private static final Logger log = LoggerFactory.getLogger(ProducerController.class);

    private final Producerservice service;

    @Autowired
    public ProducerController(Producerservice service) {
        this.service = service;
    }

    @GetMapping()
    public ResponseEntity<List<ProducerGetResponseDto>> findAll(@RequestParam (required = false) String name ){
        log.debug("request received for findAll");
        var producers = service.findAll(name);
        var producerGetResponseDtos = MAPPER.toProducerGetResposeDto(producers);
        return ResponseEntity.ok(producerGetResponseDtos);
    }

    @GetMapping("{id}")
    public ResponseEntity<ProducerGetResponseDto> findById(@PathVariable Long id){
        var producer = service.findByIdOrThowNotFound(id);
        var producerGetResponseDto = MAPPER.toProducerGetResponseDto(producer);
        return ResponseEntity.ok(producerGetResponseDto);

    }
    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE, headers = "x-api-key")
    public ResponseEntity<ProducerGetResponseDto> save(@RequestBody ProducerPostRequestDto producerPostRequestDto, @RequestHeader HttpHeaders headers){

        var producer = MAPPER.toProducer(producerPostRequestDto);
        var producerSaved = service.save(producer);
        var producerGetResponse = MAPPER.toProducerGetResponseDto(producerSaved);
        return ResponseEntity.status(HttpStatus.CREATED).body(producerGetResponse);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping
    public ResponseEntity<Void> update(@RequestBody ProducerPutRequestDto request) {

        var producerToUpdate = MAPPER.toProducer(request);
        service.update(producerToUpdate);
        return ResponseEntity.noContent().build();
    }

}
