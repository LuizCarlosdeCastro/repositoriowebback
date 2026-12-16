package br.com.ifba.repositoriowebback.lote.entity;

import br.com.ifba.repositoriowebback.infraestructure.entity.PersistenceEntity;
import br.com.ifba.repositoriowebback.produto.entity.Produto;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Entity @Getter @Setter
public class Lote extends PersistenceEntity {
    private String codigo;
    private LocalDate validade;
    private int quantidade;
    @ManyToOne(optional = false) private Produto produto;
}
