package br.com.ifba.repositoriowebback.usuario.service;

import br.com.ifba.repositoriowebback.infraestructure.email.EmailService;
import br.com.ifba.repositoriowebback.infraestructure.exception.BusinessException;
import br.com.ifba.repositoriowebback.usuario.entity.Usuario;
import br.com.ifba.repositoriowebback.usuario.repository.UsuarioIRepository;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Códigos de 6 dígitos enviados por e-mail: confirmação de cadastro e troca de senha. */
@Service
@RequiredArgsConstructor
@Transactional(noRollbackFor = BusinessException.class)
public class ContaService {
    private static final BCryptPasswordEncoder CRIPTO = new BCryptPasswordEncoder();
    private final UsuarioIRepository usuarios;
    private final EmailService email;

    public void enviarCodigo(String endereco) {
        usuarios.findByEmail(endereco).ifPresent(u -> {
            String codigo = String.format("%06d", new SecureRandom().nextInt(1_000_000));
            u.setCodigoHash(CRIPTO.encode(codigo));
            u.setCodigoExpira(LocalDateTime.now().plusMinutes(15));
            u.setTentativas(0);
            email.enviar(u.getEmail(), "seu código", "Olá, " + u.getNome() + "! Seu código é " + codigo + " (vale 15 minutos).");
        });
    }

    public void confirmar(String endereco, String codigo) {
        validar(endereco, codigo).setConfirmado(true);
    }

    public void redefinir(String endereco, String codigo, String senha) {
        if (senha == null || senha.length() < 6) throw new BusinessException("A senha precisa de 6 caracteres");
        Usuario u = validar(endereco, codigo);
        u.setSenha(CRIPTO.encode(senha));
        u.setConfirmado(true);
    }

    private Usuario validar(String endereco, String codigo) {
        Usuario u = usuarios.findByEmail(endereco).orElse(null);
        if (u == null || u.getCodigoHash() == null || u.getTentativas() >= 5
                || LocalDateTime.now().isAfter(u.getCodigoExpira()))
            throw new BusinessException("Código inválido ou expirado. Peça um novo.");
        if (codigo == null || !CRIPTO.matches(codigo, u.getCodigoHash())) {
            u.setTentativas(u.getTentativas() + 1);
            throw new BusinessException("Código inválido ou expirado. Peça um novo.");
        }
        u.setCodigoHash(null);
        return u;
    }
}
