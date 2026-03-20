package ContaBancaria;

public class Conta {

    private double saldo;
    private double limite;

    public Conta(double saldo, double limite) {
        this.saldo = saldo;
        this.limite = limite;
    }

    public void depositar(double valor) {
        saldo += valor;
        System.out.println("Depósito de R$" + valor + " realizado. Saldo: R$" + saldo);
    }

    public void sacar(double valor) {
        if (saldo + limite >= valor) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado. Saldo: R$" + saldo);
        } else {
            System.out.println("Saldo insuficiente para sacar R$" + valor);
        }
    }

    public void exibirStatus() {
        if (saldo < 0) {
            System.out.println("Conta usando cheque especial! Saldo: R$" + saldo);
        } else {
            System.out.println("Conta no positivo. Saldo: R$" + saldo);
        }
    }
}