package com.farmacia.commons;

import com.farmacia.domain.Producer;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
public class ProducerUtils {

    public List<Producer> newProducerList() {
        var dateTime = "2024-08-06T10:36:59.441524";
        var formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSSSS");
        var localDateTime = LocalDateTime.parse(dateTime, formatter);

        var pilula = Producer.builder().id(1L).nome("Paracetamol").preco(BigDecimal.valueOf(10.00)).quantEstoque(50).dataCadastro(localDateTime).build();
        var gotas = Producer.builder().id(2L).nome("Dipirona").preco(BigDecimal.valueOf(5.00)).quantEstoque(100).dataCadastro(localDateTime).build();

       return new ArrayList<>(List.of(pilula, gotas));
    }

    public Producer newProducerToSave() {
        return Producer.builder().id(99L).nome("MAPPA").preco(BigDecimal.valueOf(10.00)).quantEstoque(50).dataCadastro(LocalDateTime.now()).build();
    }
}
