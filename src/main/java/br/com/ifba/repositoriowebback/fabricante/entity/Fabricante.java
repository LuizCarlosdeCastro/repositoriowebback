package br.com.ifba.repositoriowebback.fabricante.entity;

import br.com.ifba.repositoriowebback.infraestructure.entity.PersistenceEntity;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity @Getter @Setter
public class Fabricante extends PersistenceEntity {
    private String nome;
}
