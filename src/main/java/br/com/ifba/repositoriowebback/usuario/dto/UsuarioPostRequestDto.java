package br.com.ifba.repositoriowebback.usuario.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioPostRequestDto {

    @JsonProperty(value = "nome")
    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    @NotBlank(message = "O email é obrigatório")
    @Email(message = "O email deve ser válido")
    @JsonProperty(value = "email")
    private String email;

    @NotBlank(message = "O login é obrigatório")
    @JsonProperty(value = "login")
    private String login;

    @NotBlank(message = "A senha é obrigatória")
    @JsonProperty(value = "senha")
    private String senha;

    @NotBlank(message = "O tipo de usuário é obrigatório")
    @JsonProperty(value = "tipoUsuario")
    private String tipoUsuario;
}