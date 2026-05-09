public class ClasseProduto {
    private String nome;
    private double preco;

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void aplicarDesconto(double desconto) {
        double valorDoDesconto = (desconto / 100) * preco;
        double precoComDesconto = preco - valorDoDesconto;
        System.out.println("Total da compra com desconto: " + precoComDesconto);
    }
}