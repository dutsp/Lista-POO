package ContaBancaria;

public class Main {
    public static void main(String[] args) {

        Conta conta = new Conta(1000, 500);

        conta.depositar(200);
        conta.sacar(1800);
        conta.sacar(100);
        conta.exibirStatus();
    }
}