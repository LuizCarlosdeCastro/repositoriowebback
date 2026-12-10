package br.com.ifba.repositoriowebback.usuario.service;

import br.com.ifba.repositoriowebback.infraestructure.exception.BusinessException;
import br.com.ifba.repositoriowebback.infraestructure.exception.ResourceNotFoundException;
import br.com.ifba.repositoriowebback.infraestructure.exception.UnauthorizedException;
import br.com.ifba.repositoriowebback.mapper.ObjectMapperUtil;
import br.com.ifba.repositoriowebback.usuario.dto.*;
import br.com.ifba.repositoriowebback.usuario.entity.Usuario;
import br.com.ifba.repositoriowebback.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class UsuarioService implements UsuarioIService {

    private final UsuarioRepository usuarioRepository;
    private final ObjectMapperUtil objectMapperUtil;
    private final WebClient webClient;

    // ---------------------- Entidade ----------------------

    @Override
    @Transactional
    public Usuario save(Usuario usuario) {
        if (usuario.getNome() == null || usuario.getNome().isBlank()) {
            throw new BusinessException("Nome não pode estar vazio");
        }
        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            throw new BusinessException("Email não pode ser vazio");
        }
        if (usuario.getSenha() == null || usuario.getSenha().isBlank()) {
            throw new BusinessException("Senha não pode ser vazia");
        }
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new BusinessException("Já existe um usuário cadastrado com este e-mail");
        }
        if (usuarioRepository.existsByLogin(usuario.getLogin())) {
            throw new BusinessException("Este login já está em uso");
        }

        if (usuario.getTipoUsuario() == null || usuario.getTipoUsuario().isBlank()) {
            usuario.setTipoUsuario("COMUM");
        }
        usuario.setDataCadastro(LocalDate.now());

        return usuarioRepository.save(usuario);
    }

    @Override
    public Page<UsuarioGetResponseDto> findAll(Pageable pageable) {
        return usuarioRepository.findAll(pageable)
                .map(usuario -> objectMapperUtil.map(usuario, UsuarioGetResponseDto.class));
    }

    @Override
    public Usuario findById(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com o ID: " + id));
    }

    @Override
    @Transactional
    public Usuario update(Long id, Usuario usuarioAtualizado) {
        if (usuarioAtualizado.getNome() == null || usuarioAtualizado.getNome().isBlank()) {
            throw new BusinessException("Nome não pode estar vazio");
        }
        if (usuarioAtualizado.getEmail() == null || usuarioAtualizado.getEmail().isBlank()) {
            throw new BusinessException("Email não pode ser vazio");
        }
        if (usuarioAtualizado.getSenha() == null || usuarioAtualizado.getSenha().isBlank()) {
            throw new BusinessException("Senha não pode ser vazia");
        }
        if (usuarioAtualizado.getLogin() == null || usuarioAtualizado.getLogin().isBlank()) {
            throw new BusinessException("Login não pode ser vazio");
        }

        Usuario usuarioExistente = this.findById(id);

        if (!usuarioExistente.getEmail().equals(usuarioAtualizado.getEmail())
                && usuarioRepository.existsByEmail(usuarioAtualizado.getEmail())) {
            throw new BusinessException("Já existe outro usuário utilizando este e-mail");
        }
        if (!usuarioExistente.getLogin().equals(usuarioAtualizado.getLogin())
                && usuarioRepository.existsByLogin(usuarioAtualizado.getLogin())) {
            throw new BusinessException("Já existe outro usuário utilizando este login");
        }

        usuarioExistente.setLogin(usuarioAtualizado.getLogin());
        usuarioExistente.setNome(usuarioAtualizado.getNome());
        usuarioExistente.setEmail(usuarioAtualizado.getEmail());
        usuarioExistente.setSenha(usuarioAtualizado.getSenha());
        usuarioExistente.setTipoUsuario(usuarioAtualizado.getTipoUsuario());

        return usuarioRepository.save(usuarioExistente);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        this.findById(id);
        usuarioRepository.deleteById(id);
    }

    // ---------------------- DTO (Entidade <-> DTO via ObjectMapperUtil) ----------------------

    @Override
    @Transactional
    public UsuarioGetResponseDto saveDto(UsuarioPostRequestDto dto) {
        Usuario usuarioEntity = objectMapperUtil.map(dto, Usuario.class);
        Usuario usuarioSalvo = this.save(usuarioEntity);
        return objectMapperUtil.map(usuarioSalvo, UsuarioGetResponseDto.class);
    }

    @Override
    public Page<UsuarioGetResponseDto> findAllWithDto(Pageable pageable) {
        return this.findAll(pageable)
                .map(usuario -> objectMapperUtil.map(usuario, UsuarioGetResponseDto.class));
    }

    @Override
    public UsuarioGetResponseDto findByIdWithDto(Long id) {
        return objectMapperUtil.map(this.findById(id), UsuarioGetResponseDto.class);
    }

    @Override
    @Transactional
    public UsuarioGetResponseDto updateDto(Long id, UsuarioPutRequestDto dto) {
        Usuario usuarioEntity = objectMapperUtil.map(dto, Usuario.class);
        Usuario usuarioAtualizado = this.update(id, usuarioEntity);
        return objectMapperUtil.map(usuarioAtualizado, UsuarioGetResponseDto.class);
    }

    @Override
    public UsuarioGetResponseDto login(UsuarioLoginRequestDto loginDto) {
        return usuarioRepository.findByLoginAndSenha(loginDto.getLogin(), loginDto.getSenha())
                .map(usuario -> objectMapperUtil.map(usuario, UsuarioGetResponseDto.class))
                .orElseThrow(() -> new UnauthorizedException("Login ou senha inválidos"));
    }

    public EnderecoResponseDto buscarEnderecoPorCep(String cep) {
        return this.webClient
                .get()
                .uri("/{cep}/json/", cep)
                .retrieve()
                .bodyToMono(EnderecoResponseDto.class)
                .block();
    }
}
