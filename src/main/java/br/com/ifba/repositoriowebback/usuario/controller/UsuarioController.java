package br.com.ifba.repositoriowebback.usuario.controller;

import br.com.ifba.repositoriowebback.usuario.dto.EnderecoResponseDto;
import br.com.ifba.repositoriowebback.usuario.dto.UsuarioGetResponseDto;
import br.com.ifba.repositoriowebback.usuario.dto.UsuarioLoginRequestDto;
import br.com.ifba.repositoriowebback.usuario.dto.UsuarioPostRequestDto;
import br.com.ifba.repositoriowebback.usuario.dto.UsuarioPutRequestDto;
import br.com.ifba.repositoriowebback.usuario.service.UsuarioIService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
@RequestMapping("/usuarios")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UsuarioController implements UsuarioIController {

    private final UsuarioIService usuarioService;

    @Override
    @GetMapping("/findall")
    public ResponseEntity<Page<UsuarioGetResponseDto>> findAll(
            @PageableDefault(page = 0, size = 10, sort = "id") Pageable pageable) {
        return ResponseEntity.ok(usuarioService.findAll(pageable));
    }

    @Override
    @GetMapping(path = "/findbyid/{id}")
    public ResponseEntity<UsuarioGetResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(this.usuarioService.findByIdWithDto(id));
    }

    @Override
    @PostMapping(path = "/save")
    public ResponseEntity<UsuarioGetResponseDto> save(@RequestBody @Valid UsuarioPostRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.usuarioService.saveDto(dto));
    }

    @Override
    @PutMapping(path = "/update/{id}")
    public ResponseEntity<UsuarioGetResponseDto> update(@PathVariable("id") Long id, @RequestBody @Valid UsuarioPutRequestDto dto) {
        return ResponseEntity.ok(this.usuarioService.updateDto(id, dto));
    }

    @Override
    @DeleteMapping(path = "/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        usuarioService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @Override
    @PostMapping("/login")
    public ResponseEntity<UsuarioGetResponseDto> login(@RequestBody @Valid UsuarioLoginRequestDto loginDto) {
        return ResponseEntity.ok(usuarioService.login(loginDto));
    }

    @GetMapping("/cep/{cep}")
    public ResponseEntity<EnderecoResponseDto> buscarCep(@PathVariable String cep) {
        return ResponseEntity.ok(usuarioService.buscarEnderecoPorCep(cep));
    }
}
