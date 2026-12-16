package br.com.ifba.repositoriowebback.produto.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ImagemPostRequestDto {
    @NotBlank(message = "Escolha uma imagem")
    @Size(max = 3_000_000, message = "Imagem muito grande")
    private String imagem;
}
