package br.com.ifba.repositoriowebback.fabricante.controller;

import br.com.ifba.repositoriowebback.fabricante.dto.FabricanteGetResponseDto;
import br.com.ifba.repositoriowebback.fabricante.dto.FabricantePostRequestDto;
import br.com.ifba.repositoriowebback.fabricante.service.FabricanteIService;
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
@RequestMapping("/fabricantes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FabricanteController implements FabricanteIController {
    private final FabricanteIService service;

    @Override
    @GetMapping("")
    public List<FabricanteGetResponseDto> listar() {
        return service.listar();
    }

    @Override
    @PostMapping("")
    public FabricanteGetResponseDto salvar(@RequestBody @Valid FabricantePostRequestDto dto) {
        return service.salvar(dto);
    }
}
