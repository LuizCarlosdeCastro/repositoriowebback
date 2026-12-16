package br.com.ifba.repositoriowebback.usuario.repository;

import java.util.List;
import br.com.ifba.repositoriowebback.usuario.entity.Usuario;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioIRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    Optional<Usuario> findByLogin(String login);
    boolean existsByEmail(String email);
    boolean existsByLogin(String login);
    List<Usuario> findByTipoUsuarioAndConfirmadoTrue(String tipoUsuario);
}
