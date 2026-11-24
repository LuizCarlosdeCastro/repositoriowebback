package br.com.ifba.repositoriowebback.usuario.repository;

import br.com.ifba.repositoriowebback.usuario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByLoginAndSenha(String login, String senha);
    boolean existsByEmail(String email);
    boolean existsByLogin(String login);
}