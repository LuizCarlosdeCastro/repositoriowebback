package br.com.ifba.repositoriowebback.venda.repository;

import br.com.ifba.repositoriowebback.venda.entity.Venda;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendaIRepository extends JpaRepository<Venda, Long> {
    List<Venda> findByDataGreaterThanEqual(LocalDateTime inicio);
}
