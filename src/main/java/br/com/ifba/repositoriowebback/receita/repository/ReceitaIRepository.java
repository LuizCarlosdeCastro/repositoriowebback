package br.com.ifba.repositoriowebback.receita.repository;

import br.com.ifba.repositoriowebback.receita.entity.Receita;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReceitaIRepository extends JpaRepository<Receita, Long> {}
