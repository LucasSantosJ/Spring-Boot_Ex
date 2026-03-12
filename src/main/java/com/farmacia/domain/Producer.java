package com.farmacia.domain;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Builder
@Getter
@Setter
@AllArgsConstructor
public class Producer {

    private Long id;
    private String nome;
    private BigDecimal preco;
    private Integer quantEstoque;
    private LocalDateTime dataCadastro;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Producer producer = (Producer) o;
        return Objects.equals(id, producer.id) && Objects.equals(nome, producer.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome);
    }
}
