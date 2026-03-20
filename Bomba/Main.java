package Bomba;

public class Main {
    public static void main(String[] args) {

        BombaCombustivel bomba = new BombaCombustivel("Gasolina", 6.50, 500);

        bomba.exibirStatus();
        bomba.abastecerPorValor(100);
        bomba.abastecerPorLitro(30);
        bomba.abastecerPorLitro(600); // insuficiente
        bomba.exibirStatus();
    }
}