package br.com.ifba.repositoriowebback.notificacao.service;

import br.com.ifba.repositoriowebback.infraestructure.email.EmailService;
import br.com.ifba.repositoriowebback.infraestructure.mapper.ObjectMapperUtil;
import br.com.ifba.repositoriowebback.notificacao.dto.NotificacaoGetResponseDto;
import br.com.ifba.repositoriowebback.notificacao.entity.Notificacao;
import br.com.ifba.repositoriowebback.notificacao.repository.NotificacaoIRepository;
import br.com.ifba.repositoriowebback.pedido.entity.Pedido;
import br.com.ifba.repositoriowebback.usuario.entity.Usuario;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificacaoService implements NotificacaoIService {
    private final NotificacaoIRepository repository;
    private final EmailService email;
    private final ObjectMapperUtil mapper;
    @Value("${farmacia.email.destino}")
    private String emailFarmacia;

    @Override
    public void avisarFarmacia(Pedido pedido, String acao) {
        notificar(pedido, null, "Pedido #" + pedido.getId() + " " + acao + " (" + pedido.getCliente().getNome() + ")",
                emailFarmacia);
    }

    @Override
    public void avisarCliente(Pedido pedido, String acao) {
        notificar(pedido, pedido.getCliente(), "Seu pedido #" + pedido.getId() + " foi " + acao,
                pedido.getCliente().getEmail());
    }

    @Override
    public List<NotificacaoGetResponseDto> listar(Long usuarioId) {
        return mapper.mapAll(usuarioId == null ? repository.findTop20ByDestinatarioIsNullOrderByDataDesc()
                : repository.findTop20ByDestinatarioIdOrderByDataDesc(usuarioId), NotificacaoGetResponseDto.class);
    }

    @Override
    public void marcarLidas(Long usuarioId) {
        (usuarioId == null ? repository.findByDestinatarioIsNullAndLidaFalse()
                : repository.findByDestinatarioIdAndLidaFalse(usuarioId)).forEach(n -> n.setLida(true));
    }

    private void notificar(Pedido pedido, Usuario destinatario, String texto, String para) {
        Notificacao n = new Notificacao();
        n.setPedido(pedido);
        n.setDestinatario(destinatario);
        n.setData(LocalDateTime.now());
        n.setMensagem(texto);
        repository.save(n);
        email.enviar(para, "pedido #" + pedido.getId(), texto);
    }
}
