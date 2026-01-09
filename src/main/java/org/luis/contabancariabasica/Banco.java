package org.luis.contabancariabasica;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;
;
    private List<Cliente> clientes = new ArrayList<>();

    public void adicionarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void imprimirClientes() {
        System.out.println("=== Clientes do Banco ===");
        for (Cliente cliente : clientes) {
            System.out.println(cliente.getNome());
        }
    }
}
