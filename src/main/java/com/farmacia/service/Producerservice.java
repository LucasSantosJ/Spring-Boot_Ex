package com.farmacia.service;
import com.farmacia.domain.Producer;
import com.farmacia.repository.ProducerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class Producerservice {

    private final ProducerRepository producerRepository;

    @Autowired
    public Producerservice(ProducerRepository producerRepository) {
        this.producerRepository = producerRepository;
    }


    public List<Producer> findAll(String name){
        return name == null ? producerRepository.findAll() : producerRepository.findByName(name);
    }

    public Producer findByIdOrThowNotFound(Long id){
        return producerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "producer not found"));
    }
    public Producer save(Producer producer){
        return producerRepository.save(producer);
    }

    public void delete(Long id){
        var producer = findByIdOrThowNotFound(id);
        producerRepository.delete(producer);
    }

    public void update(Producer producerToUpdate){
        var producer = findByIdOrThowNotFound(producerToUpdate.getId());
        producerToUpdate.setDataCadastro(producer.getDataCadastro());

        producerRepository.update(producerToUpdate);
    }
}
