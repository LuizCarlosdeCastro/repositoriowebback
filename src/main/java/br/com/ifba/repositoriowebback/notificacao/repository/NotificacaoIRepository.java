package br.com.ifba.repositoriowebback.notificacao.repository;

import br.com.ifba.repositoriowebback.notificacao.entity.Notificacao;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificacaoIRepository extends JpaRepository<Notificacao, Long> {
    List<Notificacao> findTop20ByDestinatarioIsNullOrderByDataDesc();
    List<Notificacao> findTop20ByDestinatarioIdOrderByDataDesc(Long id);
    List<Notificacao> findByDestinatarioIsNullAndLidaFalse();
    List<Notificacao> findByDestinatarioIdAndLidaFalse(Long id);
}
