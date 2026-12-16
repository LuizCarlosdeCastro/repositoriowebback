package br.com.ifba.repositoriowebback.pedido.service;

import br.com.ifba.repositoriowebback.cliente.entity.Cliente;
import br.com.ifba.repositoriowebback.cliente.service.ClienteIService;
import br.com.ifba.repositoriowebback.endereco.entity.Endereco;
import br.com.ifba.repositoriowebback.infraestructure.exception.BusinessException;
import br.com.ifba.repositoriowebback.infraestructure.exception.ResourceNotFoundException;
import br.com.ifba.repositoriowebback.infraestructure.mapper.ObjectMapperUtil;
import br.com.ifba.repositoriowebback.lote.service.LoteIService;
import br.com.ifba.repositoriowebback.notificacao.service.NotificacaoIService;
import br.com.ifba.repositoriowebback.pedido.dto.AceitarRequestDto;
import br.com.ifba.repositoriowebback.pedido.dto.PedidoGetResponseDto;
import br.com.ifba.repositoriowebback.pedido.dto.PedidoPostRequestDto;
import br.com.ifba.repositoriowebback.pedido.entity.ItemPedido;
import br.com.ifba.repositoriowebback.pedido.entity.Pedido;
import br.com.ifba.repositoriowebback.pedido.entity.StatusPedido;
import br.com.ifba.repositoriowebback.pedido.repository.PedidoIRepository;
import br.com.ifba.repositoriowebback.produto.entity.Produto;
import br.com.ifba.repositoriowebback.produto.repository.ProdutoIRepository;
import br.com.ifba.repositoriowebback.usuario.repository.UsuarioIRepository;
import br.com.ifba.repositoriowebback.venda.dto.ItemPostRequestDto;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class PedidoService implements PedidoIService {
    private final PedidoIRepository repository;
    private final ProdutoIRepository produtos;
    private final UsuarioIRepository usuarios;
    private final LoteIService lotes;
    private final NotificacaoIService notificacoes;
    private final ClienteIService clientes;
    private final ObjectMapperUtil mapper;

    @Override
    public List<PedidoGetResponseDto> listar(Long clienteId) {
        return mapper.mapAll(clienteId == null ? repository.findAllByOrderByDataDesc()
                : repository.findByClienteIdOrderByDataDesc(clienteId), PedidoGetResponseDto.class);
    }

    @Override
    public PedidoGetResponseDto criar(PedidoPostRequestDto dto) {
        Pedido pedido = new Pedido();
        pedido.setCliente(usuarios.findById(dto.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não encontrado")));
        Endereco e = new Endereco();
        e.setCep(dto.getCep());
        e.setLogradouro(dto.getLogradouro());
        e.setNumero(dto.getNumero());
        e.setBairro(dto.getBairro());
        e.setCidade(dto.getCidade());
        e.setUf(dto.getUf());
        pedido.setEndereco(e);
        BigDecimal total = BigDecimal.ZERO;
        boolean exige = false;
        for (ItemPostRequestDto i : dto.getItens()) {
            Produto produto = produtos.findById(i.getProdutoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Produto não encontrado"));
            exige |= produto.isExigeReceita();
            ItemPedido item = new ItemPedido();
            item.setPedido(pedido);
            item.setProduto(produto);
            item.setQuantidade(i.getQuantidade());
            item.setPrecoUnitario(produto.getPreco());
            pedido.getItens().add(item);
            total = total.add(produto.getPreco().multiply(BigDecimal.valueOf(i.getQuantidade())));
        }
        if (exige) {
            if (dto.getReceita() == null || !dto.getReceita().startsWith("data:image/"))
                throw new BusinessException("Envie a imagem da receita");
            Cliente cadastro = clientes.porUsuario(dto.getClienteId());
            if (cadastro.getCpf() == null || cadastro.getTelefone() == null)
                throw new BusinessException("Informe seu CPF e telefone para pedir remédio com receita");
            pedido.setReceita(dto.getReceita());
        }
        pedido.setTotal(total);
        pedido.setData(LocalDateTime.now());
        pedido.setStatus(StatusPedido.PENDENTE);
        repository.save(pedido);
        notificacoes.avisarFarmacia(pedido, "recebido");
        return mapper.map(pedido, PedidoGetResponseDto.class);
    }

    @Override
    public void aceitar(Long id, AceitarRequestDto dto) {
        Pedido pedido = pendente(id);
        pedido.getItens().forEach(i -> lotes.baixarEstoque(i.getProduto(), i.getQuantidade()));
        responder(pedido, StatusPedido.ACEITO);
        pedido.setDataEntrega(dto.getDataEntrega());
        notificacoes.avisarCliente(pedido, "aceito! Vai para entrega em " + dto.getDataEntrega().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
    }

    @Override
    public void recusar(Long id) {
        Pedido pedido = pendente(id);
        responder(pedido, StatusPedido.RECUSADO);
        notificacoes.avisarCliente(pedido, "recusado pela farmácia");
    }

    @Override
    public void cancelar(Long id) {
        Pedido pedido = pendente(id);
        responder(pedido, StatusPedido.CANCELADO);
        notificacoes.avisarFarmacia(pedido, "cancelado pelo cliente");
    }

    private Pedido pendente(Long id) {
        Pedido p = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pedido não encontrado"));
        if (p.getStatus() != StatusPedido.PENDENTE) throw new BusinessException("Este pedido já foi respondido");
        return p;
    }

    private void responder(Pedido pedido, StatusPedido status) {
        pedido.setStatus(status);
        pedido.setDataResposta(LocalDateTime.now());
    }
}
