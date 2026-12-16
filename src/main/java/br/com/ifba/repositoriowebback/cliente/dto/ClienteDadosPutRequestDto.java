package br.com.ifba.repositoriowebback.cliente.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class ClienteDadosPutRequestDto {
    @NotBlank(message = "Informe o CPF")
    @Pattern(regexp = "\\d{11}", message = "CPF deve ter 11 dígitos")
    private String cpf;
    @NotBlank(message = "Informe o telefone")
    private String telefone;
    @NotBlank(message = "Informe o CEP")
    @Pattern(regexp = "\\d{8}", message = "CEP deve ter 8 dígitos")
    private String cep;
    private String logradouro;
    private String numero;
    private String bairro;
    private String cidade;
    private String uf;
}
