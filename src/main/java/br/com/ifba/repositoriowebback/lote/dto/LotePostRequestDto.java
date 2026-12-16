package br.com.ifba.repositoriowebback.lote.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LotePostRequestDto {
    @NotNull
    private Long produtoId;
    @NotBlank
    private String codigo;
    @NotNull @Future(message = "A validade deve ser futura")
    private LocalDate validade;
    @Positive
    private int quantidade;
}
