package br.com.ifba.repositoriowebback.notificacao.entity;

import br.com.ifba.repositoriowebback.infraestructure.entity.PersistenceEntity;
import br.com.ifba.repositoriowebback.pedido.entity.Pedido;
import br.com.ifba.repositoriowebback.usuario.entity.Usuario;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Entity @Getter @Setter
public class Notificacao extends PersistenceEntity {
    private String mensagem;
    private boolean lida;
    private LocalDateTime data;
    @ManyToOne(optional = false) private Pedido pedido;
    /** null = aviso para a farmácia */
    @ManyToOne private Usuario destinatario;
}
