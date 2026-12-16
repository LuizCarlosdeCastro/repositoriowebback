package br.com.ifba.repositoriowebback.receita.controller;

import br.com.ifba.repositoriowebback.receita.dto.ReceitaGetResponseDto;
import br.com.ifba.repositoriowebback.receita.dto.ReceitaPostRequestDto;
import br.com.ifba.repositoriowebback.receita.service.ReceitaIService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/receitas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReceitaController implements ReceitaIController {
    private final ReceitaIService service;

    @Override
    @GetMapping("")
    public List<ReceitaGetResponseDto> listar() {
        return service.listar();
    }

    @Override
    @PostMapping("")
    public ReceitaGetResponseDto salvar(@RequestBody @Valid ReceitaPostRequestDto dto) {
        return service.salvar(dto);
    }
}
