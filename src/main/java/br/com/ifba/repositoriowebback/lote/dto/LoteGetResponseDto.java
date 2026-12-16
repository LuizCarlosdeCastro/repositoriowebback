package br.com.ifba.repositoriowebback.lote.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class LoteGetResponseDto {
    private Long id;
    private String codigo;
    private LocalDate validade;
    private int quantidade;
    private String produtoNome;
}
