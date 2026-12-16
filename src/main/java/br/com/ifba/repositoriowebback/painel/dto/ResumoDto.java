package br.com.ifba.repositoriowebback.painel.dto;

import java.math.BigDecimal;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResumoDto {
    private long vendasHoje;
    private BigDecimal faturamentoHoje;
    private List<String> estoqueBaixo;
    private List<String> vencendo;
}
