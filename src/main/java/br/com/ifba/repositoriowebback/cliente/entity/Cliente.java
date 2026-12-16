package br.com.ifba.repositoriowebback.cliente.entity;

import br.com.ifba.repositoriowebback.usuario.entity.Usuario;
import br.com.ifba.repositoriowebback.endereco.entity.Endereco;
import br.com.ifba.repositoriowebback.infraestructure.entity.PersistenceEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Entity @Getter @Setter
public class Cliente extends PersistenceEntity {
    private String nome;
    @Column(unique = true) private String cpf;
    private String telefone;
    @OneToOne private Usuario usuario;
    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true) private Endereco endereco;
}
