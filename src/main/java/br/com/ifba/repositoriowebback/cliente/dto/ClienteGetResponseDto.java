package br.com.ifba.repositoriowebback.cliente.dto;

import lombok.Data;

@Data
public class ClienteGetResponseDto {
    private Long id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private String enderecoCep;
    private String enderecoLogradouro;
    private String enderecoNumero;
    private String enderecoBairro;
    private String enderecoCidade;
    private String enderecoUf;
}
