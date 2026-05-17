package exercicios.aula3.ContaBancaria;

public class ContaBancariaAula3 {

    protected double saldo;

    public void depositar(double valor){
        saldo += valor;
        System.out.println("Saldo: " + saldo);
    }

    public void sacar(double valor){
        if (valor > saldo){
            System.out.println("Saldo insuficiente!");
        } else {
            saldo -= valor;
            System.out.println("Saque realizado! Saldo atual: " + saldo);
        }
    }

    public void verSaldo(){
        System.out.println("Saldo: " + saldo);
    }
}
