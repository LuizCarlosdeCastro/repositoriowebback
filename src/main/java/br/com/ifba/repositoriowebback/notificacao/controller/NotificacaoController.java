package br.com.ifba.repositoriowebback.notificacao.controller;

import br.com.ifba.repositoriowebback.notificacao.dto.NotificacaoGetResponseDto;
import br.com.ifba.repositoriowebback.notificacao.service.NotificacaoIService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notificacoes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class NotificacaoController implements NotificacaoIController {
    private final NotificacaoIService service;

    @Override
    @GetMapping("")
    public List<NotificacaoGetResponseDto> listar(@RequestParam(required = false) Long usuarioId) {
        return service.listar(usuarioId);
    }

    @Override
    @PutMapping("/lidas")
    public void marcarLidas(@RequestParam(required = false) Long usuarioId) {
        service.marcarLidas(usuarioId);
    }
}
