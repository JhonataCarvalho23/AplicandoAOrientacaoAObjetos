public class MediaDoAluno {
    public static void main(String[] args) {
        AlunoNota aluno1 = new AlunoNota();

        aluno1.adicionarNota(10);
        aluno1.adicionarNota(6);
        aluno1.adicionarNota(7);
        aluno1.adicionarNota(4);

        aluno1.calcularMedia();
    }
}
