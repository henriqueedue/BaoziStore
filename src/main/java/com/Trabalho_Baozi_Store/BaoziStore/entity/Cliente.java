package com.Trabalho_Baozi_Store.BaoziStore.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Entidade Cliente representa um cliente da Baozi Store.
 */
@Entity
@Table(name = "clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(name = "cliente_desde")
    private LocalDate clienteDesde;

    // Construtor padrão (obrigatório para JPA)
    public Cliente() {
    }

    // Construtor com parâmetros
    public Cliente(String nome, LocalDate clienteDesde) {
        this.nome = nome;
        this.clienteDesde = clienteDesde;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getClienteDesde() {
        return clienteDesde;
    }

    public void setClienteDesde(LocalDate clienteDesde) {
        this.clienteDesde = clienteDesde;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", clienteDesde=" + clienteDesde +
                '}';
    }
}