package Lampadinha;

public class Main {
    public static void main(String[] args) {

        Lampada lampada = new Lampada();

        lampada.ligar();
        System.out.println("A lâmpada está ligada.");
        System.out.println("Ligada: " + lampada.ligada + " Potência: " + lampada.potencia + "W");

        System.out.println();

        lampada.desligar();
        System.out.println("A lâmpada está desligada.");
        System.out.println("Ligada: " + lampada.ligada + " Potência: " + lampada.potencia + "W");

        System.out.println();

        lampada.meioligada();
        System.out.println("A lâmpada está meio ligada.");
        System.out.println("Ligada: " + lampada.ligada + " Potência: " + lampada.potencia + "W");
    }
}