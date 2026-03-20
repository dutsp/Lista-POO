package Estoque;

public class Produto {

    private String nome;
    private double precoCusto;
    private double precoVenda;
    private int qtdEstoque;

    public Produto(String nome, double precoCusto, double precoVenda, int qtdEstoque) {
        this.nome = nome;
        this.precoCusto = precoCusto;
        this.precoVenda = precoVenda;
        this.qtdEstoque = qtdEstoque;
    }

    public double lucroPresumido() {
        return (precoVenda - precoCusto) * qtdEstoque;
    }

    public void vender(int qtd) {
        if (qtd <= qtdEstoque) {
            qtdEstoque -= qtd;
            System.out.println("Venda de " + qtd + " unidade(s) realizada. Estoque: " + qtdEstoque);
        } else {
            System.out.println("Estoque insuficiente");
        }
    }

    public void exibirInfo() {
        System.out.println("Produto: " + nome + " | Estoque: " + qtdEstoque + " | Lucro presumido: R$" + lucroPresumido());
    }
}