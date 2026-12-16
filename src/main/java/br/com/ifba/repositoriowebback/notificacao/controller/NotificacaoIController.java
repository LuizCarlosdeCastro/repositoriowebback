package br.com.ifba.repositoriowebback.notificacao.controller;

import br.com.ifba.repositoriowebback.notificacao.dto.NotificacaoGetResponseDto;
import java.util.List;

public interface NotificacaoIController {
    List<NotificacaoGetResponseDto> listar(Long usuarioId);
    void marcarLidas(Long usuarioId);
}
