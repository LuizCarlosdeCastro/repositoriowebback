package br.com.ifba.repositoriowebback.usuario.service;

import br.com.ifba.repositoriowebback.infraestructure.exception.BusinessException;
import br.com.ifba.repositoriowebback.mapper.ObjectMapperUtil;
import br.com.ifba.repositoriowebback.usuario.dto.UsuarioGetResponseDto;
import br.com.ifba.repositoriowebback.usuario.dto.UsuarioPostRequestDto;
import br.com.ifba.repositoriowebback.usuario.entity.Usuario;
import br.com.ifba.repositoriowebback.usuario.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class UsuarioService implements UsuarioIService {

    private final UsuarioRepository usuarioRepository;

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
    public UsuarioGetResponseDto saveDto(UsuarioPostRequestDto dto) {
        Usuario usuarioEntity = ObjectMapperUtil.map(dto, Usuario.class);
        Usuario usuarioSalvo = this.save(usuarioEntity);
        return ObjectMapperUtil.map(usuarioSalvo, UsuarioGetResponseDto.class);
    }

    @Override
    public Page<Usuario> findAll(Pageable pageable) {
        return usuarioRepository.findAll(pageable);
    }

    @Override
    public Page<UsuarioGetResponseDto> findAllWithDto(Pageable pageable) {
        return this.findAll(pageable).map(usuario -> ObjectMapperUtil.map(usuario, UsuarioGetResponseDto.class));
    }

    @Override
    public Usuario findById(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Usuário não encontrado com o ID: " + id));
    }

    @Override
    public UsuarioGetResponseDto findByIdWithDto(Long id) {
        return ObjectMapperUtil.map(this.findById(id), UsuarioGetResponseDto.class);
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
    public UsuarioGetResponseDto updateDto(Long id, UsuarioPostRequestDto dto) {
        Usuario usuarioEntity = ObjectMapperUtil.map(dto, Usuario.class);
        Usuario usuarioAtualizado = this.update(id, usuarioEntity);
        return ObjectMapperUtil.map(usuarioAtualizado, UsuarioGetResponseDto.class);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        this.findById(id);
        usuarioRepository.deleteById(id);
    }

    @Override
    public UsuarioGetResponseDto login(UsuarioPostRequestDto loginDto) {
        if (loginDto.getLogin() == null || loginDto.getSenha() == null) {
            return null;
        }
        return usuarioRepository.findByLoginAndSenha(loginDto.getLogin(), loginDto.getSenha())
                .map(usuario -> ObjectMapperUtil.map(usuario, UsuarioGetResponseDto.class))
                .orElse(null);
    }
}