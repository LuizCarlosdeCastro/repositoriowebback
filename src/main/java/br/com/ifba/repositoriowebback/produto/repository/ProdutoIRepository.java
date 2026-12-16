package br.com.ifba.repositoriowebback.produto.repository;

import br.com.ifba.repositoriowebback.produto.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoIRepository extends JpaRepository<Produto, Long> {}
