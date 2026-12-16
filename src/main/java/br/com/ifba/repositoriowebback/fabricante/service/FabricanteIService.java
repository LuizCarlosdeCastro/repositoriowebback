package br.com.ifba.repositoriowebback.fabricante.service;

import br.com.ifba.repositoriowebback.fabricante.dto.FabricanteGetResponseDto;
import br.com.ifba.repositoriowebback.fabricante.dto.FabricantePostRequestDto;
import java.util.List;

public interface FabricanteIService {
    List<FabricanteGetResponseDto> listar();
    FabricanteGetResponseDto salvar(FabricantePostRequestDto dto);
}
