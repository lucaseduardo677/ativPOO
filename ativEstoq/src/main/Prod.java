package main;

public class Prod {
    public String nome;
    public double preco;
    public long qtd;

    public Prod(String nome, double preco, long qtd) {
        this.nome = nome;
        this.preco = preco;
        this.qtd = qtd;
    }

    public double tot() {
        return preco * qtd;
    }

    public void add(long q) {
        qtd += q;
    }

    public boolean sub(long q) {
        if (q > qtd) {
            return false;
        }
        qtd -= q;
        return true;
    }

    public void info() {
        System.out.printf("Produto: %s | Preço: R$ %.2f | Estoque: %d | Valor Total: R$ %.2f\n", nome, preco, qtd, tot());
    }
}