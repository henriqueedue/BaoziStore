package com.Trabalho_Baozi_Store.BaoziStore.repository;


import com.Trabalho_Baozi_Store.BaoziStore.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository para a entidade Pedido.
 */
@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}