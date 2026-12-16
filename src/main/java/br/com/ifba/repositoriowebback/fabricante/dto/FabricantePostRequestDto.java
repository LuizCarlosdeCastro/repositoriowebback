package br.com.ifba.repositoriowebback.fabricante.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FabricantePostRequestDto {
    @NotBlank(message = "O nome é obrigatório")
    private String nome;
}
