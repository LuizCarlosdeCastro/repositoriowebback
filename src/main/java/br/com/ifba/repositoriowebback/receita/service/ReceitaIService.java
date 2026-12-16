package br.com.ifba.repositoriowebback.receita.service;

import br.com.ifba.repositoriowebback.receita.dto.ReceitaGetResponseDto;
import br.com.ifba.repositoriowebback.receita.dto.ReceitaPostRequestDto;
import br.com.ifba.repositoriowebback.receita.entity.Receita;
import java.util.List;

public interface ReceitaIService {
    List<ReceitaGetResponseDto> listar();
    ReceitaGetResponseDto salvar(ReceitaPostRequestDto dto);
    Receita usar(Long receitaId, Long clienteId);
}
