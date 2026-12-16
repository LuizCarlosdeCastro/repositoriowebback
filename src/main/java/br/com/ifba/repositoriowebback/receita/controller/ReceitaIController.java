package br.com.ifba.repositoriowebback.receita.controller;

import br.com.ifba.repositoriowebback.receita.dto.ReceitaGetResponseDto;
import br.com.ifba.repositoriowebback.receita.dto.ReceitaPostRequestDto;
import java.util.List;

public interface ReceitaIController {
    List<ReceitaGetResponseDto> listar();
    ReceitaGetResponseDto salvar(ReceitaPostRequestDto dto);
}
