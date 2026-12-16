package br.com.ifba.repositoriowebback.usuario.service;

import br.com.ifba.repositoriowebback.usuario.dto.EnderecoResponseDto;
import br.com.ifba.repositoriowebback.usuario.dto.UsuarioGetResponseDto;
import br.com.ifba.repositoriowebback.usuario.dto.UsuarioLoginRequestDto;
import br.com.ifba.repositoriowebback.usuario.dto.UsuarioPostRequestDto;
import br.com.ifba.repositoriowebback.usuario.dto.UsuarioPutRequestDto;
import br.com.ifba.repositoriowebback.usuario.entity.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UsuarioIService {
    // Operações sobre a entidade
    Usuario save(Usuario usuario);
    Page<UsuarioGetResponseDto> findAll(Pageable pageable);
    Usuario findById(Long id);
    Usuario update(Long id, Usuario usuarioAtualizado);
    void delete(Long id);

    // Operações com DTO (usadas pelo controller)
    UsuarioGetResponseDto saveDto(UsuarioPostRequestDto dto);
    Page<UsuarioGetResponseDto> findAllWithDto(Pageable pageable);
    UsuarioGetResponseDto findByIdWithDto(Long id);
    UsuarioGetResponseDto updateDto(Long id, UsuarioPutRequestDto dto);
    UsuarioGetResponseDto login(UsuarioLoginRequestDto loginDto);
    EnderecoResponseDto buscarEnderecoPorCep(String cep);
}
