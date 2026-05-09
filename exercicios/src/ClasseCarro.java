public class ClasseCarro {
    String nome;
    int ano;
    String cor;
    int anoAtual;
    int idade;

    void calcularIdade(){
        idade = anoAtual - ano;
    }

    void exibirFicha(){
        System.out.println("Nome: " + nome);
        System.out.println("Ano: " + ano);
        System.out.println("Cor: " + cor);
        System.out.println("Idade: " + idade);
    }
}
