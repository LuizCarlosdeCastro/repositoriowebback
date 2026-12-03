package br.com.ifba.repositoriowebback.mapper;

import org.modelmapper.ModelMapper;
import org.modelmapper.config.Configuration;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.stereotype.Component;

import java.util.List;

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
