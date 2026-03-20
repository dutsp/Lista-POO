package Login;

public class Usuario {

    private String login;
    private String senha;
    private int tentativasFalhas;
    private boolean bloqueado;

    public Usuario(String login, String senha) {
        this.login = login;
        this.senha = senha;
        this.tentativasFalhas = 0;
        this.bloqueado = false;
    }

    public boolean autenticar(String senha) {
        if (bloqueado) {
            System.out.println("Usuário bloqueado! Contate o suporte.");
            return false;
        }
        if (this.senha.equals(senha)) {
            tentativasFalhas = 0;
            System.out.println("Login realizado com sucesso!");
            return true;
        } else {
            tentativasFalhas++;
            System.out.println("Senha incorreta. Tentativas: " + tentativasFalhas);
            if (tentativasFalhas >= 3) {
                bloqueado = true;
                System.out.println("Usuário bloqueado após 3 tentativas!");
            }
            return false;
        }
    }
}