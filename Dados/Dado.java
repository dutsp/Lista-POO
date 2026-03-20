package Dados;

public class Dado {

    public int rolar() {
        return (int) (Math.random() * 6) + 1;
    }
}