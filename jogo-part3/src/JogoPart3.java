import java.util.Random;
import java.util.Scanner;

public class JogoPart3 {
    private Scanner leitor = new Scanner(System.in);

    public void desejaJogar(){
        int opcao;

        System.out.println("\n--- BEM VINDO AO JOGO DA ADIVINHAÇÃO ---");
        System.out.println("\nDeseja jogar? ([1] Sim ou [2] Não)");
        opcao = leitor.nextInt();

        if (opcao == 1){
            jogar();
        } else {
            System.out.println("Encerrando programa...");
            System.out.println("Progama encerrado!");
        }
    }

    public void desejaJogarNovamente(){
        int opcao;
        System.out.println("\nVocê deseja jogar novamente? ([1] Sim ou [2] Não)");
        opcao = leitor.nextInt();

        if (opcao == 1){
            jogar();
        } else {
            System.out.println("Encerrando programa...");
            System.out.println("Programa encerrado!");
        }
    }

    public void jogar(){
        int numeroSecreto = new Random().nextInt(30);
        int tentativas = 0;
        int numeroDoUsuario = 0;

        while (tentativas < 5){
            System.out.println("\nDigite um número de 1 à 30 para tentar adivinhar o número secreto");
            numeroDoUsuario = leitor.nextInt();
            tentativas++;

            if (numeroDoUsuario == numeroSecreto && tentativas == 1){
                System.out.println("\nParabéns! Você acertou o número secreto na primeira tentativa!");
               desejaJogarNovamente();

            } else if (numeroDoUsuario == numeroSecreto){
                System.out.println("\nParabéns! Você acertou o número secreto em " + tentativas + " tentativas.");
                desejaJogarNovamente();

            } else if (numeroDoUsuario > numeroSecreto && tentativas < 5){
                System.out.println("\nTentativa: " + tentativas);
                System.out.println("Errou! Tente um número menor");

            } else if (numeroDoUsuario < numeroSecreto && tentativas < 5){
                System.out.println("\nTentativa: " + tentativas);
                System.out.println("Errou! Tente um número maior");

            } else {
                System.out.println("\nVocê atingiu o limite de tentativas. O número secreto era: " + numeroSecreto + ".");
                desejaJogarNovamente();
            }
        }
    }
}