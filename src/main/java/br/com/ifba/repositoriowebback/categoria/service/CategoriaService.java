package br.com.ifba.repositoriowebback.categoria.service;

import br.com.ifba.repositoriowebback.categoria.dto.CategoriaGetResponseDto;
import br.com.ifba.repositoriowebback.categoria.dto.CategoriaPostRequestDto;
import br.com.ifba.repositoriowebback.categoria.entity.Categoria;
import br.com.ifba.repositoriowebback.categoria.repository.CategoriaIRepository;
import br.com.ifba.repositoriowebback.infraestructure.mapper.ObjectMapperUtil;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoriaService implements CategoriaIService {
    private final CategoriaIRepository repository;
    private final ObjectMapperUtil mapper;

    @Override
    public List<CategoriaGetResponseDto> listar() {
        return mapper.mapAll(repository.findAll(), CategoriaGetResponseDto.class);
    }

    @Override
    public CategoriaGetResponseDto salvar(CategoriaPostRequestDto dto) {
        return mapper.map(repository.save(mapper.map(dto, Categoria.class)), CategoriaGetResponseDto.class);
    }
}
