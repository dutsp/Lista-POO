package Elevador;

public class Elevador {

    private int andarAtual;
    private double pesoAtual;
    private double pesoMaximo;

    public Elevador(double pesoMaximo) {
        this.andarAtual = 0;
        this.pesoAtual = 0;
        this.pesoMaximo = pesoMaximo;
    }

    public void entrar(double pesoPessoa) {
        pesoAtual += pesoPessoa;
        System.out.println("Pessoa de " + pesoPessoa + "kg entrou. Peso atual: " + pesoAtual + "kg");
        if (pesoAtual > pesoMaximo) {
            System.out.println("ALERTA: Sobrecarga! O elevador não pode subir.");
        }
    }

    public void sair(double pesoPessoa) {
        pesoAtual -= pesoPessoa;
        System.out.println("Pessoa de " + pesoPessoa + "kg saiu. Peso atual: " + pesoAtual + "kg");
    }

    public void exibirStatus() {
        System.out.println("Andar: " + andarAtual + " | Peso: " + pesoAtual + "/" + pesoMaximo + "kg");
    }
}