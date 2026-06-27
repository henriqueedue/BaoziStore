package com.Trabalho_Baozi_Store.BaoziStore.controller;


import com.Trabalho_Baozi_Store.BaoziStore.entity.Cliente;
import com.Trabalho_Baozi_Store.BaoziStore.entity.Pedido;
import com.Trabalho_Baozi_Store.BaoziStore.entity.Produto;
import com.Trabalho_Baozi_Store.BaoziStore.repository.ClienteRepository;
import com.Trabalho_Baozi_Store.BaoziStore.repository.PedidoRepository;
import com.Trabalho_Baozi_Store.BaoziStore.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controller REST para a entidade Pedido.
 */
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoController(PedidoRepository pedidoRepository, ClienteRepository clienteRepository, ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    /**
     * POST /api/pedidos - Criar novo pedido
     */
    @PostMapping
    public ResponseEntity<Pedido> criarPedido(@RequestBody Pedido pedido) {
        Pedido novoPedido = pedidoRepository.save(pedido);
        return new ResponseEntity<>(novoPedido, HttpStatus.CREATED);
    }

    /**
     * GET /api/pedidos/{id} - Consultar pedido por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPedidoPorId(@PathVariable Long id) {
        Optional<Pedido> pedido = pedidoRepository.findById(id);
        return pedido.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/pedidos - Listar todos os pedidos
     */
    @GetMapping
    public ResponseEntity<List<Pedido>> listarTodosPedidos() {
        List<Pedido> pedidos = pedidoRepository.findAll();
        return ResponseEntity.ok(pedidos);
    }

    /**
     * DELETE /api/pedidos/{id} - Apagar pedido por ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirPedido(@PathVariable Long id) {
        if (!pedidoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        pedidoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * PUT /api/pedidos/{id} - Atualizar pedido
     */
    @PutMapping("/{id}")
    public ResponseEntity<Pedido> atualizarPedido(@PathVariable Long id, @RequestBody Pedido pedidoAtualizado) {
        Optional<Pedido> pedidoExistente = pedidoRepository.findById(id);
        if (pedidoExistente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        pedidoAtualizado.setId(id);
        Pedido salvo = pedidoRepository.save(pedidoAtualizado);
        return ResponseEntity.ok(salvo);
    }
}