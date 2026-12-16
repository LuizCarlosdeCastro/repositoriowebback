package br.com.ifba.repositoriowebback.categoria.controller;

import br.com.ifba.repositoriowebback.categoria.dto.CategoriaGetResponseDto;
import br.com.ifba.repositoriowebback.categoria.dto.CategoriaPostRequestDto;
import br.com.ifba.repositoriowebback.categoria.service.CategoriaIService;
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
@RequestMapping("/categorias")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CategoriaController implements CategoriaIController {
    private final CategoriaIService service;

    @Override
    @GetMapping("")
    public List<CategoriaGetResponseDto> listar() {
        return service.listar();
    }

    @Override
    @PostMapping("")
    public CategoriaGetResponseDto salvar(@RequestBody @Valid CategoriaPostRequestDto dto) {
        return service.salvar(dto);
    }
}
