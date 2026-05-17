package exercicios.aula3.ContaBancaria;

public class ContaCorrente extends ContaBancariaAula3{

    private double tarifaMensal;

    public void cobrarTarifaMensal(){
        saldo -= tarifaMensal;
        System.out.println("Tarifa mensal de " + tarifaMensal + " cobrada. Saldo atual: " + saldo);
    }
}
