package br.com.ifba.repositoriowebback.fabricante.service;

import br.com.ifba.repositoriowebback.fabricante.dto.FabricanteGetResponseDto;
import br.com.ifba.repositoriowebback.fabricante.dto.FabricantePostRequestDto;
import br.com.ifba.repositoriowebback.fabricante.entity.Fabricante;
import br.com.ifba.repositoriowebback.fabricante.repository.FabricanteIRepository;
import br.com.ifba.repositoriowebback.infraestructure.mapper.ObjectMapperUtil;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class FabricanteService implements FabricanteIService {
    private final FabricanteIRepository repository;
    private final ObjectMapperUtil mapper;

    @Override
    public List<FabricanteGetResponseDto> listar() {
        return mapper.mapAll(repository.findAll(), FabricanteGetResponseDto.class);
    }

    @Override
    public FabricanteGetResponseDto salvar(FabricantePostRequestDto dto) {
        return mapper.map(repository.save(mapper.map(dto, Fabricante.class)), FabricanteGetResponseDto.class);
    }
}
