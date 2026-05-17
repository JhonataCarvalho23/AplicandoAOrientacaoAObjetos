package exercicios.aula3.ContaBancaria;

public class TesteContaBancaria {
    public static void main(String[] args) {

        ContaBancariaAula3 conta = new ContaBancariaAula3();
        conta.depositar(3000);
        conta.verSaldo();

        ContaCorrente contaCorrente = new ContaCorrente();
        contaCorrente.depositar(200);
        contaCorrente.sacar(50);
        contaCorrente.verSaldo();
        contaCorrente.cobrarTarifaMensal();
        contaCorrente.verSaldo();
    }
}
