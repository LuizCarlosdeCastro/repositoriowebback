package br.com.ifba.repositoriowebback.painel.service;

import br.com.ifba.repositoriowebback.lote.service.LoteIService;
import br.com.ifba.repositoriowebback.painel.dto.ResumoDto;
import br.com.ifba.repositoriowebback.pedido.entity.Pedido;
import br.com.ifba.repositoriowebback.pedido.entity.StatusPedido;
import br.com.ifba.repositoriowebback.pedido.repository.PedidoIRepository;
import br.com.ifba.repositoriowebback.produto.service.ProdutoIService;
import br.com.ifba.repositoriowebback.venda.entity.Venda;
import br.com.ifba.repositoriowebback.venda.repository.VendaIRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class PainelService implements PainelIService {
    private final VendaIRepository vendas;
    private final PedidoIRepository pedidos;
    private final ProdutoIService produtos;
    private final LoteIService lotes;

    @Override
    public ResumoDto resumo() {
        LocalDateTime inicio = LocalDate.now().atStartOfDay();
        List<Venda> balcao = vendas.findByDataGreaterThanEqual(inicio);
        List<Pedido> online = pedidos.findByStatusAndDataRespostaGreaterThanEqual(StatusPedido.ACEITO, inicio);
        BigDecimal total = balcao.stream().map(Venda::getTotal).reduce(BigDecimal.ZERO, BigDecimal::add)
                .add(online.stream().map(Pedido::getTotal).reduce(BigDecimal.ZERO, BigDecimal::add));
        List<String> baixo = produtos.listar().stream().filter(p -> p.getEstoque() <= p.getEstoqueMinimo())
                .map(p -> p.getNome() + " (" + p.getEstoque() + ")").toList();
        return new ResumoDto(balcao.size() + online.size(), total, baixo, lotes.vencendo());
    }
}
