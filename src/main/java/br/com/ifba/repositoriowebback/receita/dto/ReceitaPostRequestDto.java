package br.com.ifba.repositoriowebback.receita.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReceitaPostRequestDto {
    @NotNull
    private Long clienteId;
    @NotBlank
    private String medico;
    @NotBlank
    private String crm;
    @NotNull @PastOrPresent
    private LocalDate dataEmissao;
}
