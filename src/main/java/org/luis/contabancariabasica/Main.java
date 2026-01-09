package org.luis.contabancariabasica;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        System.out.println("=== Criação de ContaCorrente Bancária ===");

        Cliente luis = new Cliente();
        luis.setNome("luis");
        Cliente pedro = new Cliente();
        pedro.setNome("pedro");

        Banco banco = new Banco();
        banco.adicionarCliente(luis);
        banco.adicionarCliente(pedro);

        Conta cc = new ContaCorrente(luis);
        Conta ccPedro = new ContaCorrente(pedro);
        cc.depositar(100.0);
        Conta poupanca = new ContaPoupanca(luis);
        Conta poupancaPedro = new ContaPoupanca(pedro);
        cc.transferir(80.0, poupanca);

        cc.imprimirExtrato();
        ccPedro.imprimirExtrato();
        poupanca.imprimirExtrato();
        poupancaPedro.imprimirExtrato();

        banco.imprimirClientes();

        scanner.close();
    }
}