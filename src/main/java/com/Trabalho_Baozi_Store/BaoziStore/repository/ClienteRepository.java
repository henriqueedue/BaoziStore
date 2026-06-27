package com.Trabalho_Baozi_Store.BaoziStore.repository;



import com.Trabalho_Baozi_Store.BaoziStore.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository para a entidade Cliente.
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}