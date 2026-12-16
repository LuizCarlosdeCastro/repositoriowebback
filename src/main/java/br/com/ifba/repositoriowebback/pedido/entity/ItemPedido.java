package br.com.ifba.repositoriowebback.pedido.entity;

import br.com.ifba.repositoriowebback.infraestructure.entity.PersistenceEntity;
import br.com.ifba.repositoriowebback.produto.entity.Produto;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Entity @Getter @Setter
public class ItemPedido extends PersistenceEntity {
    private int quantidade;
    private BigDecimal precoUnitario;
    @ManyToOne(optional = false) private Pedido pedido;
    @ManyToOne(optional = false) private Produto produto;
}
