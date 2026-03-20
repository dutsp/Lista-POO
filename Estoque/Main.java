package Estoque;

public class Main {
    public static void main(String[] args) {

        Produto p = new Produto("Caderno", 5.0, 12.0, 100);

        p.exibirInfo();
        p.vender(30);
        p.vender(200);
        p.exibirInfo();
    }
}