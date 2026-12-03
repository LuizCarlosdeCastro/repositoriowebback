package br.com.ifba.repositoriowebback.usuario.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** DTO de ENTRADA para a atualização (PUT) de usuário. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioPutRequestDto {

    @JsonProperty(value = "nome")
    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    @JsonProperty(value = "email")
    @NotBlank(message = "O email é obrigatório")
    @Email(message = "O email deve ser válido")
    private String email;

    @JsonProperty(value = "login")
    @NotBlank(message = "O login é obrigatório")
    private String login;

    @JsonProperty(value = "senha")
    @NotBlank(message = "A senha é obrigatória")
    private String senha;

    @JsonProperty(value = "tipoUsuario")
    @NotBlank(message = "O tipo de usuário é obrigatório")
    private String tipoUsuario;
}
