package br.com.ifba.repositoriowebback.venda.controller;

import br.com.ifba.repositoriowebback.venda.dto.VendaGetResponseDto;
import br.com.ifba.repositoriowebback.venda.dto.VendaPostRequestDto;
import br.com.ifba.repositoriowebback.venda.service.VendaIService;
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
@RequestMapping("/vendas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VendaController implements VendaIController {
    private final VendaIService service;

    @Override
    @GetMapping("")
    public List<VendaGetResponseDto> listar() {
        return service.listar();
    }

    @Override
    @PostMapping("")
    public VendaGetResponseDto salvar(@RequestBody @Valid VendaPostRequestDto dto) {
        return service.salvar(dto);
    }
}
