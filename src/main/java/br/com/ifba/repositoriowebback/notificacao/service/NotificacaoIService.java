package br.com.ifba.repositoriowebback.notificacao.service;

import br.com.ifba.repositoriowebback.notificacao.dto.NotificacaoGetResponseDto;
import br.com.ifba.repositoriowebback.pedido.entity.Pedido;
import java.util.List;

public interface NotificacaoIService {
    void avisarFarmacia(Pedido pedido, String acao);
    void avisarCliente(Pedido pedido, String acao);
    List<NotificacaoGetResponseDto> listar(Long usuarioId);
    void marcarLidas(Long usuarioId);
}
