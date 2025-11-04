package com.bank;

public class CuentaBancariaService {
    private double saldo;

    public CuentaBancariaService(double saldoInicial) {
        if (saldoInicial < 0) throw new IllegalArgumentException("Saldo inicial inválido");
        this.saldo = saldoInicial;
    }

    public double obtenerSaldo() {
        return saldo;
    }

    public void depositar(double monto) {
        if (monto < 0) throw new IllegalArgumentException("Monto inválido");
        this.saldo += monto;
    }

    public void retirar(double monto) {
        if (monto < 0) throw new IllegalArgumentException("Monto inválido");
        if (monto > saldo) throw new IllegalStateException("Saldo insuficiente");
        this.saldo -= monto;
    }

    public void transferir(CuentaBancariaService destino, double monto) {
        if (destino == null) throw new IllegalArgumentException("Destino nulo");
        if (monto < 0) throw new IllegalArgumentException("Monto inválido");
        if (monto > this.saldo) throw new IllegalStateException("Saldo insuficiente");
        this.saldo -= monto;
        destino.saldo += monto;
    }

    public double calcularInteresMensual(double tasaMensual) {
        if (tasaMensual < 0) throw new IllegalArgumentException("Tasa inválida");
        return this.saldo * tasaMensual;
    }
}
