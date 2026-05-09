public class Carro {
    public static void main(String[] args) {
        ClasseCarro carro1 = new ClasseCarro();

        carro1.nome = "Jac j6";
        carro1.ano = 2012;
        carro1.cor = "Prata";
        carro1.anoAtual = 2026;
        carro1.calcularIdade();

        carro1.exibirFicha();
    }
}
