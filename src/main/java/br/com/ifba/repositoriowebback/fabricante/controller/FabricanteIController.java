package br.com.ifba.repositoriowebback.fabricante.controller;

import br.com.ifba.repositoriowebback.fabricante.dto.FabricanteGetResponseDto;
import br.com.ifba.repositoriowebback.fabricante.dto.FabricantePostRequestDto;
import java.util.List;

public interface FabricanteIController {
    List<FabricanteGetResponseDto> listar();
    FabricanteGetResponseDto salvar(FabricantePostRequestDto dto);
}
