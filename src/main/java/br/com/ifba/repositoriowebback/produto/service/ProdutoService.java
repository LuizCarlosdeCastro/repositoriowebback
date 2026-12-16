package br.com.ifba.repositoriowebback.produto.service;

import br.com.ifba.repositoriowebback.produto.dto.ImagemPostRequestDto;
import br.com.ifba.repositoriowebback.infraestructure.exception.BusinessException;
import br.com.ifba.repositoriowebback.categoria.repository.CategoriaIRepository;
import br.com.ifba.repositoriowebback.fabricante.repository.FabricanteIRepository;
import br.com.ifba.repositoriowebback.infraestructure.exception.ResourceNotFoundException;
import br.com.ifba.repositoriowebback.infraestructure.mapper.ObjectMapperUtil;
import br.com.ifba.repositoriowebback.lote.service.LoteIService;
import br.com.ifba.repositoriowebback.produto.dto.ProdutoGetResponseDto;
import br.com.ifba.repositoriowebback.produto.dto.ProdutoPostRequestDto;
import br.com.ifba.repositoriowebback.produto.entity.Produto;
import br.com.ifba.repositoriowebback.produto.repository.ProdutoIRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProdutoService implements ProdutoIService {
    private final ProdutoIRepository repository;
    private final CategoriaIRepository categorias;
    private final FabricanteIRepository fabricantes;
    private final LoteIService lotes;
    private final ObjectMapperUtil mapper;

    @Override
    public List<ProdutoGetResponseDto> listar() {
        return repository.findAll().stream().map(this::resposta).toList();
    }

    @Override
    public ProdutoGetResponseDto salvar(ProdutoPostRequestDto dto) {
        return preencher(new Produto(), dto);
    }

    @Override
    public ProdutoGetResponseDto atualizar(Long id, ProdutoPostRequestDto dto) {
        return preencher(buscar(id), dto);
    }

    @Override
    public void excluir(Long id) {
        repository.delete(buscar(id));
    }

    @Override
    public Produto buscar(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
    }

    @Override
    public void atualizarImagem(Long id, ImagemPostRequestDto dto) {
        if (!dto.getImagem().startsWith("data:image/")) throw new BusinessException("Envie um arquivo de imagem");
        buscar(id).setImagem(dto.getImagem());
    }

    private ProdutoGetResponseDto preencher(Produto p, ProdutoPostRequestDto dto) {
        p.setNome(dto.getNome());
        p.setPreco(dto.getPreco());
        p.setEstoqueMinimo(dto.getEstoqueMinimo());
        p.setExigeReceita(dto.isExigeReceita());
        p.setCategoria(categorias.findById(dto.getCategoriaId()).orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrado")));
        p.setFabricante(fabricantes.findById(dto.getFabricanteId()).orElseThrow(() -> new ResourceNotFoundException("Fabricante não encontrado")));
        return resposta(repository.save(p));
    }

    private ProdutoGetResponseDto resposta(Produto p) {
        ProdutoGetResponseDto dto = mapper.map(p, ProdutoGetResponseDto.class);
        dto.setEstoque(lotes.disponivel(p.getId()));
        return dto;
    }
}
