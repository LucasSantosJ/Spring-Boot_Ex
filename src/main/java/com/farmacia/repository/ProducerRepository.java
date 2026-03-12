package com.farmacia.repository;
import com.farmacia.domain.Producer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class ProducerRepository {

    private final ProducerData producerData;

    @Autowired
    public ProducerRepository(ProducerData producerData) {
       this.producerData = producerData;
    }

    public List<Producer> findAll(){
       return producerData.getProducers();
    }

    //usar optional para buscar apenas um unico id.
    public Optional<Producer> findById(Long id){
        return producerData.getProducers().stream().filter(producer -> producer.getId().equals(id)).findFirst();
    }

    public List<Producer> findByName(String name){
        return producerData.getProducers().stream().filter(producer -> producer.getNome().equalsIgnoreCase(name)).toList();
    }

    public Producer save(Producer producer){
        producerData.getProducers().add(producer);
        return producer;
    }

    public void delete(Producer producer){
        producerData.getProducers().remove(producer);
    }

    public void update(Producer producer){
        delete(producer);
        save(producer);

    }
}
