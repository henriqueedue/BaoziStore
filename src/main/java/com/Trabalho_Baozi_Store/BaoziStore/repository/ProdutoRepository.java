package com.Trabalho_Baozi_Store.BaoziStore.repository;


import com.Trabalho_Baozi_Store.BaoziStore.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository para a entidade Produto.
 */
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}