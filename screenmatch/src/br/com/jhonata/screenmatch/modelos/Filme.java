package br.com.jhonata.screenmatch.modelos;

// extends é a palavra usada para herda as caracteristicas de uma classe maior. como usar: public class NomeDaSubClasse extends NomeDaSuperClasse
public class Filme extends Titulo{
    private String diretor;

    public String getDiretor() {
        return diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }
}