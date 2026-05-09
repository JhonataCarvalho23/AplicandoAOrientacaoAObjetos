public class ClasseLivros {
    private String nome;
    private String autor;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void exibaDetalhes(){
        System.out.println("Nome do filme: " + getNome());
        System.out.println("Nome do autor: " + getAutor());
    }
}
