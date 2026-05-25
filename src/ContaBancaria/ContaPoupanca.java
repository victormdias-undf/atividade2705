package ContaBancaria;

public class ContaPoupanca extends ContaBancaria {
    protected String diaRendimento;

    public ContaPoupanca(String cliente, String numeroConta, String diaRendimento){
        super(cliente, numeroConta);
        this.diaRendimento = diaRendimento;
    }
    public void calcularNovoSaldo(double taxa){
        double NovoSaldo = this.saldo*(1+taxa);
        setSaldo(NovoSaldo);
        System.out.printf("O saldo novo é: %.2f%n", NovoSaldo);
    }
}
