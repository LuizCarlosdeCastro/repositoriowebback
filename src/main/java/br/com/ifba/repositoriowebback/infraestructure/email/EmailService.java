package br.com.ifba.repositoriowebback.infraestructure.email;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@EnableAsync
public class EmailService {
    private final JavaMailSender sender;
    @Value("${farmacia.email.ativo}") private boolean ativo;
    @Value("${spring.mail.username}") private String remetente;

    public EmailService(JavaMailSender sender) {
        this.sender = sender;
    }

    @Async
    public void enviar(String para, String assunto, String texto) {
        if (!ativo || para == null || para.isBlank()) {
            log.info("E-mail desativado. Para: {} | {} | {}", para, assunto, texto);
            return;
        }
        try {
            SimpleMailMessage m = new SimpleMailMessage();
            m.setFrom(remetente);
            m.setTo(para);
            m.setSubject("Farmácia: " + assunto);
            m.setText(texto);
            sender.send(m);
        } catch (Exception e) {
            log.error("Falha ao enviar e-mail: {}", e.getMessage());
        }
    }
}
