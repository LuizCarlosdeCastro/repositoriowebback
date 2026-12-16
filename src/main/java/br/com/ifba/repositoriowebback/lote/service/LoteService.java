package br.com.ifba.repositoriowebback.lote.service;

import br.com.ifba.repositoriowebback.infraestructure.exception.BusinessException;
import br.com.ifba.repositoriowebback.infraestructure.exception.ResourceNotFoundException;
import br.com.ifba.repositoriowebback.infraestructure.mapper.ObjectMapperUtil;
import br.com.ifba.repositoriowebback.lote.dto.LoteGetResponseDto;
import br.com.ifba.repositoriowebback.lote.dto.LotePostRequestDto;
import br.com.ifba.repositoriowebback.lote.entity.Lote;
import br.com.ifba.repositoriowebback.lote.repository.LoteIRepository;
import br.com.ifba.repositoriowebback.produto.entity.Produto;
import br.com.ifba.repositoriowebback.produto.repository.ProdutoIRepository;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class LoteService implements LoteIService {
    private final LoteIRepository repository;
    private final ProdutoIRepository produtos;
    private final ObjectMapperUtil mapper;

    @Override
    public List<LoteGetResponseDto> listar() {
        return mapper.mapAll(repository.findAll(), LoteGetResponseDto.class);
    }

    @Override
    public LoteGetResponseDto salvar(LotePostRequestDto dto) {
        Lote lote = new Lote();
        lote.setProduto(produtos.findById(dto.getProdutoId()).orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado")));
        lote.setCodigo(dto.getCodigo());
        lote.setValidade(dto.getValidade());
        lote.setQuantidade(dto.getQuantidade());
        return mapper.map(repository.save(lote), LoteGetResponseDto.class);
    }

    @Override
    public int disponivel(Long produtoId) {
        return validos(produtoId).stream().mapToInt(Lote::getQuantidade).sum();
    }

    @Override
    public void baixarEstoque(Produto produto, int falta) {
        for (Lote lote : validos(produto.getId())) {
            int usado = Math.min(falta, lote.getQuantidade());
            lote.setQuantidade(lote.getQuantidade() - usado);
            falta -= usado;
            if (falta == 0) return;
        }
        throw new BusinessException("Estoque insuficiente de " + produto.getNome());
    }

    @Override
    public List<String> vencendo() {
        return repository.findByQuantidadeGreaterThanAndValidadeLessThanEqualOrderByValidade(0, LocalDate.now().plusDays(60))
                .stream().map(l -> l.getProduto().getNome() + ", lote " + l.getCodigo() + ": " + l.getValidade()).toList();
    }

    private List<Lote> validos(Long produtoId) {
        return repository.findByProdutoIdAndQuantidadeGreaterThanAndValidadeGreaterThanEqualOrderByValidade(produtoId, 0, LocalDate.now());
    }
}
