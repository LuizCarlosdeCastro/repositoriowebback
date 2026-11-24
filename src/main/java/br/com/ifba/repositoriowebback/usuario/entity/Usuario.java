package br.com.ifba.repositoriowebback.usuario.entity;

import br.com.ifba.repositoriowebback.infraestructure.entity.PersistenceEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Usuario extends PersistenceEntity {

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String senha;

    @Column(name = "tipo_usuario", nullable = false, length = 20)
    private String tipoUsuario = "COMUM";

    @Column(nullable = false, unique = true)
    private String login;

    @Column(name = "data_cadastro")
    private LocalDate dataCadastro;
}