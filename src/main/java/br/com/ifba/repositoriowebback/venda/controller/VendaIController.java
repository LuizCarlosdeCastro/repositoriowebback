package br.com.ifba.repositoriowebback.venda.controller;

import br.com.ifba.repositoriowebback.venda.dto.VendaGetResponseDto;
import br.com.ifba.repositoriowebback.venda.dto.VendaPostRequestDto;
import java.util.List;

public interface VendaIController {
    List<VendaGetResponseDto> listar();
    VendaGetResponseDto salvar(VendaPostRequestDto dto);
}
