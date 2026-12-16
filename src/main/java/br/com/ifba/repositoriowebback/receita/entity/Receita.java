package br.com.ifba.repositoriowebback.receita.entity;

import br.com.ifba.repositoriowebback.cliente.entity.Cliente;
import br.com.ifba.repositoriowebback.infraestructure.entity.PersistenceEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Entity @Getter @Setter
public class Receita extends PersistenceEntity {
    private String medico;
    private String crm;
    private LocalDate dataEmissao;
    private boolean utilizada;
    @ManyToOne(optional = false) private Cliente cliente;
}
