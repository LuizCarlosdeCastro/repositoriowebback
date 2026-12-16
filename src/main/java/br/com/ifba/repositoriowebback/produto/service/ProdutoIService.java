package br.com.ifba.repositoriowebback.produto.service;

import br.com.ifba.repositoriowebback.produto.dto.ImagemPostRequestDto;
import br.com.ifba.repositoriowebback.produto.dto.ProdutoGetResponseDto;
import br.com.ifba.repositoriowebback.produto.dto.ProdutoPostRequestDto;
import br.com.ifba.repositoriowebback.produto.entity.Produto;
import java.util.List;

public interface ProdutoIService {
    List<ProdutoGetResponseDto> listar();
    ProdutoGetResponseDto salvar(ProdutoPostRequestDto dto);
    ProdutoGetResponseDto atualizar(Long id, ProdutoPostRequestDto dto);
    void atualizarImagem(Long id, ImagemPostRequestDto dto);
    void excluir(Long id);
    Produto buscar(Long id);
}
