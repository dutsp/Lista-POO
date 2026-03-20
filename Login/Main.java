package Login;

public class Main {
    public static void main(String[] args) {

        Usuario u = new Usuario("dudu", "senha123");

        u.autenticar("errada");
        u.autenticar("errada");
        u.autenticar("errada");
        u.autenticar("senha123"); 
    }
}