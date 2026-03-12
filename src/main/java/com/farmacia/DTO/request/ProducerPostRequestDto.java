package com.farmacia.DTO.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
@Setter
@AllArgsConstructor
public class ProducerPostRequestDto {

    private Long id;
    private String nome;
    private BigDecimal preco;
    private Integer quantEstoque;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ProducerPostRequestDto that = (ProducerPostRequestDto) o;
        return Objects.equals(id, that.id) && Objects.equals(preco, that.preco) && Objects.equals(quantEstoque, that.quantEstoque);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, preco, quantEstoque);
    }
}
