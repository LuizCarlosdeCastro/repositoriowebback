package br.com.ifba.repositoriowebback.venda.entity;

import br.com.ifba.repositoriowebback.cliente.entity.Cliente;
import br.com.ifba.repositoriowebback.infraestructure.entity.PersistenceEntity;
import br.com.ifba.repositoriowebback.receita.entity.Receita;
import br.com.ifba.repositoriowebback.usuario.entity.Usuario;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Entity @Getter @Setter
public class Venda extends PersistenceEntity {
    private LocalDateTime data;
    private BigDecimal total;
    @ManyToOne private Cliente cliente;
    @ManyToOne(optional = false) private Usuario vendedor;
    @ManyToOne private Receita receita;
    @OneToMany(mappedBy = "venda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemVenda> itens = new ArrayList<>();
}
