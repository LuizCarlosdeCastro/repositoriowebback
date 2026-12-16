package br.com.ifba.repositoriowebback.pedido.dto;

import br.com.ifba.repositoriowebback.pedido.entity.StatusPedido;
import br.com.ifba.repositoriowebback.venda.dto.ItemGetResponseDto;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import lombok.Data;

@Data
public class PedidoGetResponseDto {
    private Long id;
    private LocalDateTime data;
    private LocalDate dataEntrega;
    private BigDecimal total;
    private StatusPedido status;
    private String receita;
    private String clienteNome;
    private String enderecoCep;
    private String enderecoLogradouro;
    private String enderecoNumero;
    private String enderecoBairro;
    private String enderecoCidade;
    private String enderecoUf;
    private List<ItemGetResponseDto> itens;
}
