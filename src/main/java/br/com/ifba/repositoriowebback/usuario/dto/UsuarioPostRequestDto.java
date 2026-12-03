package br.com.ifba.repositoriowebback.usuario.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** DTO de ENTRADA para o cadastro (POST) de usuário. Não contém id nem dataCadastro. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioPostRequestDto {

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

    /** Opcional: se não informado, o serviço assume "COMUM". */
    @JsonProperty(value = "tipoUsuario")
    private String tipoUsuario;
}
