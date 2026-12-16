package br.com.ifba.repositoriowebback.pedido.entity;

import br.com.ifba.repositoriowebback.endereco.entity.Endereco;
import br.com.ifba.repositoriowebback.infraestructure.entity.PersistenceEntity;
import br.com.ifba.repositoriowebback.usuario.entity.Usuario;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Entity @Getter @Setter
public class Pedido extends PersistenceEntity {
    private LocalDateTime data;
    private LocalDateTime dataResposta;
    private LocalDate dataEntrega;
    private BigDecimal total;
    @Enumerated(EnumType.STRING) private StatusPedido status;
    @Lob private String receita;
    @ManyToOne(optional = false) private Usuario cliente;
    @OneToOne(cascade = CascadeType.ALL) private Endereco endereco;
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemPedido> itens = new ArrayList<>();
}
