package br.com.ifba.repositoriowebback.produto.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class ProdutoGetResponseDto {
    private Long id;
    private String nome;
    private BigDecimal preco;
    private int estoqueMinimo;
    private boolean exigeReceita;
    private Long categoriaId;
    private String categoriaNome;
    private Long fabricanteId;
    private String fabricanteNome;
    private int estoque;
    private String imagem;
}
