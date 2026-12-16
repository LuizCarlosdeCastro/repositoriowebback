package br.com.ifba.repositoriowebback.cliente.controller;

import br.com.ifba.repositoriowebback.cliente.dto.ClienteDadosPutRequestDto;
import br.com.ifba.repositoriowebback.cliente.dto.ClienteGetResponseDto;
import br.com.ifba.repositoriowebback.cliente.dto.ClientePostRequestDto;
import java.util.List;

public interface ClienteIController {
    List<ClienteGetResponseDto> listar();
    ClienteGetResponseDto conta(Long usuarioId);
    ClienteGetResponseDto atualizarDados(Long usuarioId, ClienteDadosPutRequestDto dto);
    ClienteGetResponseDto salvar(ClientePostRequestDto dto);
}
