package org.luis.contabancariabasica;

import java.math.BigDecimal;

public class Conta {

    private Integer numero;
    private String agencia;
    private String cliente;
    private BigDecimal saldo;

    public Conta(Integer numero, String conta, String cliente, BigDecimal saldo) {
        this.numero = numero;
        this.agencia = conta;
        this.cliente = cliente;
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return String.format(
                "Conta: %d%nAgência: %s%nCliente: %s%nSaldo: R$ %.2f",
                numero, agencia, cliente, saldo
        );
    }
}
