package br.com.ifba.repositoriowebback.categoria.controller;

import br.com.ifba.repositoriowebback.categoria.dto.CategoriaGetResponseDto;
import br.com.ifba.repositoriowebback.categoria.dto.CategoriaPostRequestDto;
import java.util.List;

public interface CategoriaIController {
    List<CategoriaGetResponseDto> listar();
    CategoriaGetResponseDto salvar(CategoriaPostRequestDto dto);
}
