package br.com.ifba.repositoriowebback.usuario.controller;

import br.com.ifba.repositoriowebback.usuario.dto.EnderecoResponseDto;
import br.com.ifba.repositoriowebback.usuario.dto.UsuarioGetResponseDto;
import br.com.ifba.repositoriowebback.usuario.dto.UsuarioLoginRequestDto;
import br.com.ifba.repositoriowebback.usuario.dto.UsuarioPostRequestDto;
import br.com.ifba.repositoriowebback.usuario.dto.UsuarioPutRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

public interface UsuarioIController {
    ResponseEntity<UsuarioGetResponseDto> save(UsuarioPostRequestDto usuarioPostRequestDto);
    ResponseEntity<Page<UsuarioGetResponseDto>> findAll(Pageable pageable);
    ResponseEntity<UsuarioGetResponseDto> findById(Long id);
    ResponseEntity<UsuarioGetResponseDto> update(Long id, UsuarioPutRequestDto usuarioPutRequestDto);
    ResponseEntity<Void> delete(Long id);
    ResponseEntity<UsuarioGetResponseDto> login(UsuarioLoginRequestDto loginDto);
    ResponseEntity<EnderecoResponseDto> buscarCep(@PathVariable String cep);
}
