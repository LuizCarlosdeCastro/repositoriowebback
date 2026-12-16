package br.com.ifba.repositoriowebback.lote.repository;

import br.com.ifba.repositoriowebback.lote.entity.Lote;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoteIRepository extends JpaRepository<Lote, Long> {
    List<Lote> findByProdutoIdAndQuantidadeGreaterThanAndValidadeGreaterThanEqualOrderByValidade(Long produtoId, int minimo, LocalDate hoje);
    List<Lote> findByQuantidadeGreaterThanAndValidadeLessThanEqualOrderByValidade(int minimo, LocalDate limite);
}
