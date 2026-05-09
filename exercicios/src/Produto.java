public class Produto {
    public static void main(String[] args) {
        ClasseProduto produto1 = new ClasseProduto();
        produto1.setNome("Teclado");
        produto1.setPreco(100);

        produto1.aplicarDesconto(5);
    }
}
