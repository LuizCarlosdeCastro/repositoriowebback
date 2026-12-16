package br.com.ifba.repositoriowebback.cliente.controller;

import br.com.ifba.repositoriowebback.cliente.dto.ClienteDadosPutRequestDto;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import br.com.ifba.repositoriowebback.cliente.dto.ClienteGetResponseDto;
import br.com.ifba.repositoriowebback.cliente.dto.ClientePostRequestDto;
import br.com.ifba.repositoriowebback.cliente.service.ClienteIService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ClienteController implements ClienteIController {
    private final ClienteIService service;

    @Override
    @GetMapping("")
    public List<ClienteGetResponseDto> listar() {
        return service.listar();
    }

    @Override
    @PostMapping("")
    public ClienteGetResponseDto salvar(@RequestBody @Valid ClientePostRequestDto dto) {
        return service.salvar(dto);
    }

    @Override
    @GetMapping("/conta/{usuarioId}")
    public ClienteGetResponseDto conta(@PathVariable Long usuarioId) {
        return service.conta(usuarioId);
    }

    @Override
    @PutMapping("/conta/{usuarioId}")
    public ClienteGetResponseDto atualizarDados(@PathVariable Long usuarioId, @RequestBody @Valid ClienteDadosPutRequestDto dto) {
        return service.atualizarDados(usuarioId, dto);
    }
}
