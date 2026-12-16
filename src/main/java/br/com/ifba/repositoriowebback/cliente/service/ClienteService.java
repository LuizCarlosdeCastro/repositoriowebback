package br.com.ifba.repositoriowebback.cliente.service;

import br.com.ifba.repositoriowebback.cliente.dto.ClienteDadosPutRequestDto;
import br.com.ifba.repositoriowebback.usuario.entity.Usuario;
import br.com.ifba.repositoriowebback.usuario.repository.UsuarioIRepository;
import br.com.ifba.repositoriowebback.cliente.dto.ClienteGetResponseDto;
import br.com.ifba.repositoriowebback.cliente.dto.ClientePostRequestDto;
import br.com.ifba.repositoriowebback.cliente.entity.Cliente;
import br.com.ifba.repositoriowebback.cliente.repository.ClienteIRepository;
import br.com.ifba.repositoriowebback.endereco.entity.Endereco;
import br.com.ifba.repositoriowebback.infraestructure.exception.BusinessException;
import br.com.ifba.repositoriowebback.infraestructure.exception.ResourceNotFoundException;
import br.com.ifba.repositoriowebback.infraestructure.mapper.ObjectMapperUtil;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteService implements ClienteIService {
    private final ClienteIRepository repository;
    private final UsuarioIRepository usuarios;
    private final ObjectMapperUtil mapper;

    @Override
    public List<ClienteGetResponseDto> listar() {
        // toda conta de cliente confirmada aparece na farmácia
        usuarios.findByTipoUsuarioAndConfirmadoTrue("CLIENTE").forEach(u -> porUsuario(u.getId()));
        return repository.findAll().stream().map(this::resposta).toList();
    }

    @Override
    public ClienteGetResponseDto salvar(ClientePostRequestDto dto) {
        if (repository.existsByCpf(dto.getCpf())) throw new BusinessException("CPF já cadastrado");
        Cliente c = new Cliente();
        c.setNome(dto.getNome());
        c.setCpf(dto.getCpf());
        c.setTelefone(dto.getTelefone());
        c.setEndereco(new Endereco(dto.getCep(), dto.getLogradouro(), dto.getNumero(), dto.getBairro(), dto.getCidade(), dto.getUf()));
        return mapper.map(repository.save(c), ClienteGetResponseDto.class);
    }

    @Override
    public Cliente porUsuario(Long usuarioId) {
        return repository.findByUsuarioId(usuarioId).orElseGet(() -> {
            Usuario u = usuarios.findById(usuarioId).filter(x -> "CLIENTE".equals(x.getTipoUsuario()))
                    .orElseThrow(() -> new ResourceNotFoundException("Conta de cliente não encontrada"));
            Cliente c = new Cliente();
            c.setUsuario(u);
            c.setNome(u.getNome());
            return repository.save(c);
        });
    }

    @Override
    public ClienteGetResponseDto conta(Long usuarioId) {
        return resposta(porUsuario(usuarioId));
    }

    @Override
    public ClienteGetResponseDto atualizarDados(Long usuarioId, ClienteDadosPutRequestDto dto) {
        Cliente c = porUsuario(usuarioId);
        if (repository.findByCpf(dto.getCpf()).filter(x -> !x.getId().equals(c.getId())).isPresent())
            throw new BusinessException("CPF já cadastrado");
        c.setCpf(dto.getCpf());
        c.setTelefone(dto.getTelefone());
        c.setEndereco(new Endereco(dto.getCep(), dto.getLogradouro(), dto.getNumero(), dto.getBairro(), dto.getCidade(), dto.getUf()));
        return resposta(c);
    }

    private ClienteGetResponseDto resposta(Cliente c) {
        ClienteGetResponseDto dto = mapper.map(c, ClienteGetResponseDto.class);
        if (c.getUsuario() != null) dto.setEmail(c.getUsuario().getEmail());
        return dto;
    }

    @Override
    public Cliente buscar(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado"));
    }
}
