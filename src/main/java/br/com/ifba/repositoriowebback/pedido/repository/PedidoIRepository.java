package br.com.ifba.repositoriowebback.pedido.repository;

import br.com.ifba.repositoriowebback.pedido.entity.Pedido;
import br.com.ifba.repositoriowebback.pedido.entity.StatusPedido;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoIRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findAllByOrderByDataDesc();
    List<Pedido> findByClienteIdOrderByDataDesc(Long clienteId);
    List<Pedido> findByStatusAndDataRespostaGreaterThanEqual(StatusPedido status, LocalDateTime inicio);
}
