package br.com.ifba.repositoriowebback.categoria.repository;

import br.com.ifba.repositoriowebback.categoria.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaIRepository extends JpaRepository<Categoria, Long> {}
