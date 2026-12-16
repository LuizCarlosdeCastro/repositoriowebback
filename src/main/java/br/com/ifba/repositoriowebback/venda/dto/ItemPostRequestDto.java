package br.com.ifba.repositoriowebback.venda.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemPostRequestDto {
    @NotNull
    private Long produtoId;
    @Positive
    private int quantidade;
}
