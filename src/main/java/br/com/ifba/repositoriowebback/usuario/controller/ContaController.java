package br.com.ifba.repositoriowebback.usuario.controller;

import br.com.ifba.repositoriowebback.usuario.service.ContaService;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ContaController {
    private final ContaService conta;

    @PostMapping("/codigo")
    public void codigo(@RequestBody Map<String, String> d) { conta.enviarCodigo(d.get("email")); }

    @PostMapping("/confirmar")
    public void confirmar(@RequestBody Map<String, String> d) { conta.confirmar(d.get("email"), d.get("codigo")); }

    @PostMapping("/redefinir")
    public void redefinir(@RequestBody Map<String, String> d) { conta.redefinir(d.get("email"), d.get("codigo"), d.get("senha")); }
}
