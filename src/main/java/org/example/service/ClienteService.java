package org.example.service;


import org.example.model.Cliente;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final List<Cliente> clientes = new ArrayList<>();

    public ClienteService() {
        clientes.add(new Cliente(1L, "André Silva", "andre@email.com", "16999990001"));
        clientes.add(new Cliente(2L, "Maria Souza", "maria@email.com", "16999990002"));
        clientes.add(new Cliente(3L, "João Lima", "joao@email.com", "16999990003"));
    }

    public List<Cliente> listarTodos() {
        return clientes;
    }

    public Cliente buscarPorId(Long id) {
        Optional<Cliente> cliente = clientes.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();

        return cliente.orElse(null);
    }

    public Cliente adicionar(Cliente cliente) {
        Long novoId = (long) (clientes.size() + 1);
        cliente.setId(novoId);
        clientes.add(cliente);
        return cliente;
    }
}