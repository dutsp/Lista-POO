package Agenda;

public class Main {
    public static void main(String[] args) {

        Contato contato = new Contato();

        contato.setNome("João Silva");
        contato.setTelefone("123"); 
        System.out.println("Telefone: " + contato.getTelefone());

        contato.setTelefone("41999887766"); 
        System.out.println("Nome: " + contato.getNome());
        System.out.println("Telefone: " + contato.getTelefone());
    }
}
