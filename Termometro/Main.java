package Termometro;

public class Main {
    public static void main(String[] args) {

        Termometro t = new Termometro(20);

        System.out.println("Temp atual: " + t.getTemperaturaAtual() + "°C");
        System.out.println("Em Fahrenheit: " + t.exibirFahrenheit() + "°F");

        t.aumentarTemp(10);
        System.out.println("\nApós aumentar 10°C: " + t.getTemperaturaAtual() + "°C");
        System.out.println("Em Fahrenheit: " + t.exibirFahrenheit() + "°F");

        t.diminuirTemp(5);
        System.out.println("\nApós diminuir 5°C: " + t.getTemperaturaAtual() + "°C");
        System.out.println("Em Fahrenheit: " + t.exibirFahrenheit() + "°F");
    }
}