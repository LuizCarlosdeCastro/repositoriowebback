package br.com.ifba.repositoriowebback.produto.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProdutoPostRequestDto {
    @NotBlank(message = "O nome é obrigatório")
    private String nome;
    @NotNull @Positive(message = "O preço deve ser positivo")
    private BigDecimal preco;
    @PositiveOrZero
    private int estoqueMinimo;
    private boolean exigeReceita;
    @NotNull(message = "Informe a categoria")
    private Long categoriaId;
    @NotNull(message = "Informe o fabricante")
    private Long fabricanteId;
}
