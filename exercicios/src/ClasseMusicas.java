public class ClasseMusicas {
    String nome;
    String artista;
    int anoDeLancamento;
    double avaliacao;
    int numAvaliacoes;

    void avalia(double nota){
        avaliacao += nota;
        numAvaliacoes++;
    }

    double mediaDasAvaliacoes() {
        return (avaliacao / numAvaliacoes) / 2;
    }

    void exibaFicha(){
        System.out.println("\nNome da música: " + nome);
        System.out.println("Artista: " + artista);
        System.out.println("Ano de lançamento: " + anoDeLancamento);
        System.out.println("Avaliação: " + mediaDasAvaliacoes());
        System.out.println("Total de avaliações: " + numAvaliacoes);
    }
}
