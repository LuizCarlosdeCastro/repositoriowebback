package br.com.ifba.repositoriowebback.usuario.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** DTO de ENTRADA para autenticação: apenas login e senha. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioLoginRequestDto {

    @JsonProperty(value = "login")
    @NotBlank(message = "O login é obrigatório")
    private String login;

    @JsonProperty(value = "senha")
    @NotBlank(message = "A senha é obrigatória")
    private String senha;
}
