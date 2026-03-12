package com.farmacia.DTO.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
@AllArgsConstructor
public class ProducerGetResponseDto {
    private Long id;
    private String nome;
    private BigDecimal preco;
    private Integer quantEstoque;
    private LocalDateTime dataCadastro;

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ProducerGetResponseDto that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
