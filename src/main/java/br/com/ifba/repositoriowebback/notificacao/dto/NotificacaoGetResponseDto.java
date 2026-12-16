package br.com.ifba.repositoriowebback.notificacao.dto;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class NotificacaoGetResponseDto {
    private Long id;
    private String mensagem;
    private boolean lida;
    private LocalDateTime data;
}
