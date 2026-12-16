package br.com.ifba.repositoriowebback.lote.controller;

import br.com.ifba.repositoriowebback.lote.dto.LoteGetResponseDto;
import br.com.ifba.repositoriowebback.lote.dto.LotePostRequestDto;
import br.com.ifba.repositoriowebback.lote.service.LoteIService;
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
@RequestMapping("/lotes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class LoteController implements LoteIController {
    private final LoteIService service;

    @Override
    @GetMapping("")
    public List<LoteGetResponseDto> listar() {
        return service.listar();
    }

    @Override
    @PostMapping("")
    public LoteGetResponseDto salvar(@RequestBody @Valid LotePostRequestDto dto) {
        return service.salvar(dto);
    }
}
