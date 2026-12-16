package br.com.ifba.repositoriowebback.venda.service;

import br.com.ifba.repositoriowebback.cliente.service.ClienteIService;
import br.com.ifba.repositoriowebback.infraestructure.exception.ResourceNotFoundException;
import br.com.ifba.repositoriowebback.infraestructure.mapper.ObjectMapperUtil;
import br.com.ifba.repositoriowebback.lote.service.LoteIService;
import br.com.ifba.repositoriowebback.produto.entity.Produto;
import br.com.ifba.repositoriowebback.produto.service.ProdutoIService;
import br.com.ifba.repositoriowebback.receita.service.ReceitaIService;
import br.com.ifba.repositoriowebback.usuario.repository.UsuarioIRepository;
import br.com.ifba.repositoriowebback.venda.dto.ItemPostRequestDto;
import br.com.ifba.repositoriowebback.venda.dto.VendaGetResponseDto;
import br.com.ifba.repositoriowebback.venda.dto.VendaPostRequestDto;
import br.com.ifba.repositoriowebback.venda.entity.ItemVenda;
import br.com.ifba.repositoriowebback.venda.entity.Venda;
import br.com.ifba.repositoriowebback.venda.repository.VendaIRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class VendaService implements VendaIService {
    private final VendaIRepository repository;
    private final UsuarioIRepository usuarios;
    private final ClienteIService clientes;
    private final ReceitaIService receitas;
    private final ProdutoIService produtos;
    private final LoteIService lotes;
    private final ObjectMapperUtil mapper;

    @Override
    public List<VendaGetResponseDto> listar() {
        return mapper.mapAll(repository.findAll(), VendaGetResponseDto.class);
    }

    @Override
    public VendaGetResponseDto salvar(VendaPostRequestDto dto) {
        Venda venda = new Venda();
        venda.setData(LocalDateTime.now());
        venda.setVendedor(usuarios.findById(dto.getVendedorId()).orElseThrow(() -> new ResourceNotFoundException("Vendedor não encontrado")));
        if (dto.getClienteId() != null) venda.setCliente(clientes.buscar(dto.getClienteId()));
        BigDecimal total = BigDecimal.ZERO;
        boolean precisaReceita = false;
        for (ItemPostRequestDto pedido : dto.getItens()) {
            Produto produto = produtos.buscar(pedido.getProdutoId());
            precisaReceita |= produto.isExigeReceita();
            lotes.baixarEstoque(produto, pedido.getQuantidade());
            ItemVenda item = new ItemVenda();
            item.setVenda(venda);
            item.setProduto(produto);
            item.setQuantidade(pedido.getQuantidade());
            item.setPrecoUnitario(produto.getPreco());
            venda.getItens().add(item);
            total = total.add(produto.getPreco().multiply(BigDecimal.valueOf(pedido.getQuantidade())));
        }
        if (precisaReceita) venda.setReceita(receitas.usar(dto.getReceitaId(), dto.getClienteId()));
        venda.setTotal(total);
        return mapper.map(repository.save(venda), VendaGetResponseDto.class);
    }
}
