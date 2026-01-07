package org.luis.contabancariabasica;

import java.math.BigDecimal;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        System.out.println("=== Criação de Conta Bancária ===");

        System.out.print("Digite o número da conta: ");
        Integer numeroConta = scanner.nextInt();

        System.out.print("Digite a agência: ");
        String agencia = scanner.next();

        scanner.nextLine(); // limpa o buffer

        System.out.print("Digite o nome do cliente: ");
        String cliente = scanner.nextLine();

        System.out.print("Digite o saldo inicial: ");
        BigDecimal saldo = scanner.nextBigDecimal();

        Conta conta = new Conta(numeroConta, agencia, cliente, saldo);

        System.out.println("\nConta criada com sucesso!");
        System.out.println("------------------------------");
        System.out.println(conta);

        scanner.close();
    }
}