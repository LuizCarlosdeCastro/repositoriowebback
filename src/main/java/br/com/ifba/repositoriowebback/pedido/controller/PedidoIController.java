package br.com.ifba.repositoriowebback.pedido.controller;

import br.com.ifba.repositoriowebback.pedido.dto.AceitarRequestDto;
import br.com.ifba.repositoriowebback.pedido.dto.PedidoGetResponseDto;
import br.com.ifba.repositoriowebback.pedido.dto.PedidoPostRequestDto;
import java.util.List;

public interface PedidoIController {
    List<PedidoGetResponseDto> listar(Long clienteId);
    PedidoGetResponseDto criar(PedidoPostRequestDto dto);
    void aceitar(Long id, AceitarRequestDto dto);
    void recusar(Long id);
    void cancelar(Long id);
}
