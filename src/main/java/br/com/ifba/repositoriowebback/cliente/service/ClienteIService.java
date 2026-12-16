package br.com.ifba.repositoriowebback.cliente.service;

import br.com.ifba.repositoriowebback.cliente.dto.ClienteDadosPutRequestDto;
import br.com.ifba.repositoriowebback.cliente.dto.ClienteGetResponseDto;
import br.com.ifba.repositoriowebback.cliente.dto.ClientePostRequestDto;
import br.com.ifba.repositoriowebback.cliente.entity.Cliente;
import java.util.List;

public interface ClienteIService {
    List<ClienteGetResponseDto> listar();
    ClienteGetResponseDto salvar(ClientePostRequestDto dto);
    Cliente porUsuario(Long usuarioId);
    ClienteGetResponseDto conta(Long usuarioId);
    ClienteGetResponseDto atualizarDados(Long usuarioId, ClienteDadosPutRequestDto dto);
    Cliente buscar(Long id);
}
