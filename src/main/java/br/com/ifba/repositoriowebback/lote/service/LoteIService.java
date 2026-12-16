package br.com.ifba.repositoriowebback.lote.service;

import br.com.ifba.repositoriowebback.lote.dto.LoteGetResponseDto;
import br.com.ifba.repositoriowebback.lote.dto.LotePostRequestDto;
import br.com.ifba.repositoriowebback.produto.entity.Produto;
import java.util.List;

public interface LoteIService {
    List<LoteGetResponseDto> listar();
    LoteGetResponseDto salvar(LotePostRequestDto dto);
    int disponivel(Long produtoId);
    void baixarEstoque(Produto produto, int falta);
    List<String> vencendo();
}
