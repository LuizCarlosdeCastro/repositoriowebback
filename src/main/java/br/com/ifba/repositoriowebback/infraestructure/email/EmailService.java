package br.com.ifba.repositoriowebback.infraestructure.email;

import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Slf4j
@Service
@EnableAsync
public class EmailService {
    private final WebClient webClient = WebClient.create("https://api.brevo.com/v3");

    @Value("${farmacia.email.ativo}") private boolean ativo;
    @Value("${spring.mail.username}") private String remetente;
    @Value("${BREVO_API_KEY:}") private String apiKey;

    @Async
    public void enviar(String para, String assunto, String texto) {
        if (!ativo || para == null || para.isBlank()) {
            log.info("E-mail desativado. Para: {} | {} | {}", para, assunto, texto);
            return;
        }
        try {
            Map<String, Object> body = Map.of(
                    "sender", Map.of("name", "Farmácia HealingRite", "email", remetente),
                    "to", List.of(Map.of("email", para)),
                    "subject", "Farmácia: " + assunto,
                    "textContent", texto
            );

            webClient.post()
                    .uri("/smtp/email")
                    .header("api-key", apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            log.info("E-mail enviado com sucesso para {}", para);
        } catch (Exception e) {
            log.error("Falha ao enviar e-mail via API: {}", e.getMessage());
        }
    }
}