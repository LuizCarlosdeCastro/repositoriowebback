package br.com.ifba.repositoriowebback.receita.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class ReceitaGetResponseDto {
    private Long id;
    private String medico;
    private String crm;
    private LocalDate dataEmissao;
    private boolean utilizada;
    private Long clienteId;
    private String clienteNome;
}
