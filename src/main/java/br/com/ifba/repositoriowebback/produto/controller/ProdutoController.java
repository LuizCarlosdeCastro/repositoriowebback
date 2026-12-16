package br.com.ifba.repositoriowebback.produto.controller;

import br.com.ifba.repositoriowebback.produto.dto.ImagemPostRequestDto;
import br.com.ifba.repositoriowebback.produto.dto.ProdutoGetResponseDto;
import br.com.ifba.repositoriowebback.produto.dto.ProdutoPostRequestDto;
import br.com.ifba.repositoriowebback.produto.service.ProdutoIService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProdutoController implements ProdutoIController {
    private final ProdutoIService service;

    @Override
    @GetMapping("")
    public List<ProdutoGetResponseDto> listar() {
        return service.listar();
    }

    @Override
    @PostMapping("")
    public ProdutoGetResponseDto salvar(@RequestBody @Valid ProdutoPostRequestDto dto) {
        return service.salvar(dto);
    }

    @Override
    @PutMapping("/{id}")
    public ProdutoGetResponseDto atualizar(@PathVariable Long id, @RequestBody @Valid ProdutoPostRequestDto dto) {
        return service.atualizar(id, dto);
    }

    @Override
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }

    @Override
    @PutMapping("/{id}/imagem")
    public void atualizarImagem(@PathVariable Long id, @RequestBody @Valid ImagemPostRequestDto dto) {
        service.atualizarImagem(id, dto);
    }
}
