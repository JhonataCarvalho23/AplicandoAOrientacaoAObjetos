public class AlunoNota {
    private String nome;
    private double somaDasNota;
    private int totalNotas;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void adicionarNota(double nota){
        somaDasNota += nota;
        totalNotas++;
    }

    public void calcularMedia(){
        double media = somaDasNota / totalNotas;
        System.out.println("A média das notas é: " + media);
    }
}
