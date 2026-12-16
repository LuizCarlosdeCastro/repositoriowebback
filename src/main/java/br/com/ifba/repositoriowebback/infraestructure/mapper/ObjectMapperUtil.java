package br.com.ifba.repositoriowebback.infraestructure.mapper;

import br.com.ifba.repositoriowebback.pedido.entity.ItemPedido;
import br.com.ifba.repositoriowebback.venda.entity.ItemVenda;
import br.com.ifba.repositoriowebback.venda.dto.ItemGetResponseDto;
import br.com.ifba.repositoriowebback.lote.entity.Lote;
import br.com.ifba.repositoriowebback.lote.dto.LoteGetResponseDto;
import br.com.ifba.repositoriowebback.pedido.entity.Pedido;
import br.com.ifba.repositoriowebback.pedido.dto.PedidoGetResponseDto;
import br.com.ifba.repositoriowebback.venda.entity.Venda;
import br.com.ifba.repositoriowebback.venda.dto.VendaGetResponseDto;
import br.com.ifba.repositoriowebback.produto.entity.Produto;
import br.com.ifba.repositoriowebback.produto.dto.ProdutoGetResponseDto;
import br.com.ifba.repositoriowebback.receita.entity.Receita;
import br.com.ifba.repositoriowebback.receita.dto.ReceitaGetResponseDto;
import br.com.ifba.repositoriowebback.cliente.entity.Cliente;
import br.com.ifba.repositoriowebback.cliente.dto.ClienteGetResponseDto;
import java.util.List;
import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.stereotype.Component;

/**
 * Componente responsável pela conversão entre entidades e DTOs (e vice-versa),
 * utilizando o ModelMapper.
 */
@Component
public class ObjectMapperUtil {

    private static final ModelMapper MODEL_MAPPER;

    static {
        MODEL_MAPPER = new ModelMapper();
        MODEL_MAPPER.getConfiguration()
                .setAmbiguityIgnored(true)
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setFieldMatchingEnabled(true)
                .setFieldAccessLevel(Configuration.AccessLevel.PRIVATE);

        // campos que vêm de outra entidade são mapeados de forma explícita
        MODEL_MAPPER.typeMap(ItemPedido.class, ItemGetResponseDto.class).addMappings(m -> {
            m.map(s -> s.getProduto().getNome(), ItemGetResponseDto::setProdutoNome);
        });
        MODEL_MAPPER.typeMap(ItemVenda.class, ItemGetResponseDto.class).addMappings(m -> {
            m.map(s -> s.getProduto().getNome(), ItemGetResponseDto::setProdutoNome);
        });
        MODEL_MAPPER.typeMap(Lote.class, LoteGetResponseDto.class).addMappings(m -> {
            m.map(s -> s.getProduto().getNome(), LoteGetResponseDto::setProdutoNome);
        });
        MODEL_MAPPER.typeMap(Pedido.class, PedidoGetResponseDto.class).addMappings(m -> {
            m.map(s -> s.getCliente().getNome(), PedidoGetResponseDto::setClienteNome);
            m.map(s -> s.getEndereco().getCep(), PedidoGetResponseDto::setEnderecoCep);
            m.map(s -> s.getEndereco().getLogradouro(), PedidoGetResponseDto::setEnderecoLogradouro);
            m.map(s -> s.getEndereco().getNumero(), PedidoGetResponseDto::setEnderecoNumero);
            m.map(s -> s.getEndereco().getBairro(), PedidoGetResponseDto::setEnderecoBairro);
            m.map(s -> s.getEndereco().getCidade(), PedidoGetResponseDto::setEnderecoCidade);
            m.map(s -> s.getEndereco().getUf(), PedidoGetResponseDto::setEnderecoUf);
        });
        MODEL_MAPPER.typeMap(Venda.class, VendaGetResponseDto.class).addMappings(m -> {
            m.map(s -> s.getCliente().getNome(), VendaGetResponseDto::setClienteNome);
            m.map(s -> s.getVendedor().getNome(), VendaGetResponseDto::setVendedorNome);
        });
        MODEL_MAPPER.typeMap(Produto.class, ProdutoGetResponseDto.class).addMappings(m -> {
            m.map(s -> s.getCategoria().getId(), ProdutoGetResponseDto::setCategoriaId);
            m.map(s -> s.getCategoria().getNome(), ProdutoGetResponseDto::setCategoriaNome);
            m.map(s -> s.getFabricante().getId(), ProdutoGetResponseDto::setFabricanteId);
            m.map(s -> s.getFabricante().getNome(), ProdutoGetResponseDto::setFabricanteNome);
        });
        MODEL_MAPPER.typeMap(Receita.class, ReceitaGetResponseDto.class).addMappings(m -> {
            m.map(s -> s.getCliente().getId(), ReceitaGetResponseDto::setClienteId);
            m.map(s -> s.getCliente().getNome(), ReceitaGetResponseDto::setClienteNome);
        });
        MODEL_MAPPER.typeMap(Cliente.class, ClienteGetResponseDto.class).addMappings(m -> {
            m.map(s -> s.getEndereco().getCep(), ClienteGetResponseDto::setEnderecoCep);
            m.map(s -> s.getEndereco().getLogradouro(), ClienteGetResponseDto::setEnderecoLogradouro);
            m.map(s -> s.getEndereco().getNumero(), ClienteGetResponseDto::setEnderecoNumero);
            m.map(s -> s.getEndereco().getBairro(), ClienteGetResponseDto::setEnderecoBairro);
            m.map(s -> s.getEndereco().getCidade(), ClienteGetResponseDto::setEnderecoCidade);
            m.map(s -> s.getEndereco().getUf(), ClienteGetResponseDto::setEnderecoUf);
        });
    }

    /**
     * Converte um objeto de entrada para o tipo de saída informado.
     *
     * @param object objeto de origem (entidade ou DTO)
     * @param clazz  classe de destino
     * @return objeto convertido
     */
    public <Input, Output> Output map(final Input object, final Class<Output> clazz) {
        return MODEL_MAPPER.map(object, clazz);
    }

    /**
     * Converte uma lista de objetos para uma lista do tipo de saída informado.
     */
    public <Input, Output> List<Output> mapAll(final List<Input> objects, final Class<Output> clazz) {
        return objects.stream().map(o -> this.map(o, clazz)).toList();
    }
}
