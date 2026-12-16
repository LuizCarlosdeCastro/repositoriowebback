package br.com.ifba.repositoriowebback.venda.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

@Data
public class VendaGetResponseDto {
    private Long id;
    private LocalDateTime data;
    private BigDecimal total;
    private String clienteNome;
    private String vendedorNome;
    private List<ItemGetResponseDto> itens;
}
