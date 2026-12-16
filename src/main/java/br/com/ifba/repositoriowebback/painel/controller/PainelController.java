package br.com.ifba.repositoriowebback.painel.controller;

import br.com.ifba.repositoriowebback.painel.dto.ResumoDto;
import br.com.ifba.repositoriowebback.painel.service.PainelIService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/resumo")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PainelController implements PainelIController {
    private final PainelIService service;

    @Override
    @GetMapping("")
    public ResumoDto resumo() {
        return service.resumo();
    }
}
