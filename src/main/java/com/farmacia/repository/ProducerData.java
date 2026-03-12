package com.farmacia.repository;
import com.farmacia.domain.Producer;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class ProducerData {

    private final List<Producer> producers = new ArrayList<>();

    {
        var ritalina = Producer.builder().id(1L).nome("ritalina").dataCadastro(LocalDateTime.now()).quantEstoque(Integer.bitCount(50)).preco(BigDecimal.valueOf(50.00)).build();
        var rivotril = Producer.builder().id(2L).nome("rivotril").dataCadastro(LocalDateTime.now()).quantEstoque(Integer.bitCount(20)).preco(BigDecimal.valueOf(10.00)).build();
        producers.addAll(List.of(ritalina, rivotril));
    }


    public List<Producer> getProducers() {
        return producers;
    }

}
