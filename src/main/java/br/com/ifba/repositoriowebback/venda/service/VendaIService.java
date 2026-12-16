package br.com.ifba.repositoriowebback.venda.service;

import br.com.ifba.repositoriowebback.venda.dto.VendaGetResponseDto;
import br.com.ifba.repositoriowebback.venda.dto.VendaPostRequestDto;
import java.util.List;

public interface VendaIService {
    List<VendaGetResponseDto> listar();
    VendaGetResponseDto salvar(VendaPostRequestDto dto);
}
