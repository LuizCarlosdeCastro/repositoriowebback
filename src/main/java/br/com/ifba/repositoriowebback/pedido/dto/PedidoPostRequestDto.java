package br.com.ifba.repositoriowebback.pedido.dto;

import br.com.ifba.repositoriowebback.venda.dto.ItemPostRequestDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoPostRequestDto {
    @NotNull
    private Long clienteId;
    @Pattern(regexp = "\\d{8}", message = "CEP deve ter 8 dígitos")
    private String cep;
    @NotBlank(message = "Informe a rua")
    private String logradouro;
    @NotBlank(message = "Informe o número")
    private String numero;
    private String bairro;
    @NotBlank
    private String cidade;
    @NotBlank
    private String uf;
    @Size(max = 3_000_000, message = "Imagem da receita muito grande")
    private String receita;
    @NotEmpty(message = "O carrinho está vazio")
    private List<@Valid ItemPostRequestDto> itens;
}
