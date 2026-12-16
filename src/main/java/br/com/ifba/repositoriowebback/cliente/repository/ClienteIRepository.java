package br.com.ifba.repositoriowebback.cliente.repository;

import java.util.Optional;
import br.com.ifba.repositoriowebback.cliente.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteIRepository extends JpaRepository<Cliente, Long> {
    boolean existsByCpf(String cpf);
    Optional<Cliente> findByUsuarioId(Long usuarioId);
    Optional<Cliente> findByCpf(String cpf);
}
