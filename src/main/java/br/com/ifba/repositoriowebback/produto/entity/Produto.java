package br.com.ifba.repositoriowebback.produto.entity;

import br.com.ifba.repositoriowebback.categoria.entity.Categoria;
import br.com.ifba.repositoriowebback.fabricante.entity.Fabricante;
import br.com.ifba.repositoriowebback.infraestructure.entity.PersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Entity @Getter @Setter
public class Produto extends PersistenceEntity {
    private String nome;
    private BigDecimal preco;
    private int estoqueMinimo;
    private boolean exigeReceita;
    @Column(columnDefinition = "TEXT") private String imagem;
    @ManyToOne(optional = false) private Categoria categoria;
    @ManyToOne(optional = false) private Fabricante fabricante;
}
