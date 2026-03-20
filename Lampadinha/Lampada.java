package Lampadinha;
public class Lampada {
    public boolean ligada;
    public int potencia;

    public Lampada() {
        this.ligada = false; 
        this.potencia = 0;
    }

   public void ligar() {
        this.ligada = true; 
        this.potencia = 200;
    } 
    public void desligar() {
        this.ligada = false; 
        this.potencia = 0;
    }   
    public void meioligada()
    {
        this.ligada = true; 
        this.potencia = 100; 
    }
    public void exibirEstado() {
    System.out.println("Ligada: " + ligada + " Potência: " + potencia + "W");
}
}
