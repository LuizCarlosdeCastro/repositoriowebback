package br.com.ifba.repositoriowebback.venda.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class ItemGetResponseDto {
    private String produtoNome;
    private int quantidade;
    private BigDecimal precoUnitario;
}
