package br.com.ifba.repositoriowebback.lote.controller;

import br.com.ifba.repositoriowebback.lote.dto.LoteGetResponseDto;
import br.com.ifba.repositoriowebback.lote.dto.LotePostRequestDto;
import java.util.List;

public interface LoteIController {
    List<LoteGetResponseDto> listar();
    LoteGetResponseDto salvar(LotePostRequestDto dto);
}
