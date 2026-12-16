package br.com.ifba.repositoriowebback.venda.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VendaPostRequestDto {
    @NotNull
    private Long vendedorId;
    private Long clienteId;
    private Long receitaId;
    @NotEmpty(message = "A venda precisa de itens")
    private List<@Valid ItemPostRequestDto> itens;
}
