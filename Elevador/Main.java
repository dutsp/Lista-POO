package Elevador;

public class Main {
    public static void main(String[] args) {

        Elevador e = new Elevador(300);

        e.entrar(80);
        e.entrar(90);
        e.entrar(150);
        e.exibirStatus();
        e.sair(150);
        e.exibirStatus();
    }
}