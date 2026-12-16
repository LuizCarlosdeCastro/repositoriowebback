package br.com.ifba.repositoriowebback.categoria.service;

import br.com.ifba.repositoriowebback.categoria.dto.CategoriaGetResponseDto;
import br.com.ifba.repositoriowebback.categoria.dto.CategoriaPostRequestDto;
import java.util.List;

public interface CategoriaIService {
    List<CategoriaGetResponseDto> listar();
    CategoriaGetResponseDto salvar(CategoriaPostRequestDto dto);
}
