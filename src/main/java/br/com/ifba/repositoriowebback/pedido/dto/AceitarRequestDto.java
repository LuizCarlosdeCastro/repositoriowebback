package br.com.ifba.repositoriowebback.pedido.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AceitarRequestDto {
    @NotNull(message = "Escolha a data de entrega") @FutureOrPresent(message = "A entrega não pode ser no passado")
    private LocalDate dataEntrega;
}
