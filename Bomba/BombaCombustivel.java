package Bomba;

public class BombaCombustivel {

    private String tipoCombustivel;
    private double valorLitro;
    private double quantidadeCombustivel;

    public BombaCombustivel(String tipoCombustivel, double valorLitro, double quantidadeCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
        this.valorLitro = valorLitro;
        this.quantidadeCombustivel = quantidadeCombustivel;
    }
    
    public void abastecerPorValor(double valor) {
        double litros = valor / valorLitro;
        if (litros <= quantidadeCombustivel) {
            quantidadeCombustivel -= litros;
            System.out.printf("Abastecido %.2f litros por R$%.2f. Restante: %.2f L%n", litros, valor, quantidadeCombustivel);
        } else {
            System.out.println("Combustível insuficiente na bomba!");
        }
    }

    public void abastecerPorLitro(double litros) {
        if (litros <= quantidadeCombustivel) {
            double preco = litros * valorLitro;
            quantidadeCombustivel -= litros;
            System.out.printf("Abastecido %.2f litros por R$%.2f. Restante: %.2f L%n", litros, preco, quantidadeCombustivel);
        } else {
            System.out.println("Combustível insuficiente na bomba!");
        }
    }

    public void exibirStatus() {
        System.out.println("Combustível: " + tipoCombustivel + " | Valor: R$" + valorLitro + "/L | Estoque: " + quantidadeCombustivel + "L");
    }
}