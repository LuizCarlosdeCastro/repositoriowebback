package br.com.ifba.repositoriowebback.receita.service;

import br.com.ifba.repositoriowebback.cliente.service.ClienteIService;
import br.com.ifba.repositoriowebback.infraestructure.exception.BusinessException;
import br.com.ifba.repositoriowebback.infraestructure.exception.ResourceNotFoundException;
import br.com.ifba.repositoriowebback.infraestructure.mapper.ObjectMapperUtil;
import br.com.ifba.repositoriowebback.receita.dto.ReceitaGetResponseDto;
import br.com.ifba.repositoriowebback.receita.dto.ReceitaPostRequestDto;
import br.com.ifba.repositoriowebback.receita.entity.Receita;
import br.com.ifba.repositoriowebback.receita.repository.ReceitaIRepository;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ReceitaService implements ReceitaIService {
    private final ReceitaIRepository repository;
    private final ClienteIService clientes;
    private final ObjectMapperUtil mapper;

    @Override
    public List<ReceitaGetResponseDto> listar() {
        return mapper.mapAll(repository.findAll(), ReceitaGetResponseDto.class);
    }

    @Override
    public ReceitaGetResponseDto salvar(ReceitaPostRequestDto dto) {
        Receita r = new Receita();
        r.setCliente(clientes.buscar(dto.getClienteId()));
        r.setMedico(dto.getMedico());
        r.setCrm(dto.getCrm());
        r.setDataEmissao(dto.getDataEmissao());
        return mapper.map(repository.save(r), ReceitaGetResponseDto.class);
    }

    @Override
    public Receita usar(Long receitaId, Long clienteId) {
        if (receitaId == null) throw new BusinessException("Este produto exige receita");
        Receita r = repository.findById(receitaId).orElseThrow(() -> new ResourceNotFoundException("Receita não encontrado"));
        if (!r.getCliente().getId().equals(clienteId)) throw new BusinessException("A receita é de outro cliente");
        if (r.isUtilizada() || r.getDataEmissao().isBefore(LocalDate.now().minusDays(30)))
            throw new BusinessException("Receita já utilizada ou vencida (30 dias)");
        r.setUtilizada(true);
        return r;
    }
}
