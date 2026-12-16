package br.com.ifba.repositoriowebback.pedido.controller;

import br.com.ifba.repositoriowebback.pedido.dto.AceitarRequestDto;
import br.com.ifba.repositoriowebback.pedido.dto.PedidoGetResponseDto;
import br.com.ifba.repositoriowebback.pedido.dto.PedidoPostRequestDto;
import br.com.ifba.repositoriowebback.pedido.service.PedidoIService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PedidoController implements PedidoIController {
    private final PedidoIService service;

    @Override
    @GetMapping("")
    public List<PedidoGetResponseDto> listar(@RequestParam(required = false) Long clienteId) {
        return service.listar(clienteId);
    }

    @Override
    @PostMapping("")
    public PedidoGetResponseDto criar(@RequestBody @Valid PedidoPostRequestDto dto) {
        return service.criar(dto);
    }

    @Override
    @PutMapping("/{id}/aceitar")
    public void aceitar(@PathVariable Long id, @RequestBody @Valid AceitarRequestDto dto) {
        service.aceitar(id, dto);
    }

    @Override
    @PutMapping("/{id}/recusar")
    public void recusar(@PathVariable Long id) {
        service.recusar(id);
    }

    @Override
    @PutMapping("/{id}/cancelar")
    public void cancelar(@PathVariable Long id) {
        service.cancelar(id);
    }
}
