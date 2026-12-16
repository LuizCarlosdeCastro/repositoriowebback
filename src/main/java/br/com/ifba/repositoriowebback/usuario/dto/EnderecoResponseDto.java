package br.com.ifba.repositoriowebback.usuario.dto;

import lombok.Data;

@Data
public class EnderecoResponseDto {
    private String cep;
    private String logradouro;
    private String bairro;
    private String localidade;
    private String uf;
}
