package ContaBancaria;

public class Contas {
    public static void main(String[] args) {
        ContaPoupanca contaPop = new ContaPoupanca("Daniel", "1222321-2131", "12");
        ContaEspecial contaEspec = new ContaEspecial("Geraldo", "127128121-212", 300.20);

        contaPop.setSaldo(900.90);
        contaEspec.setSaldo(1000.90);

        contaPop.sacarSaldo(172.91);
        contaEspec.sacarSaldo(1200);

        contaPop.calcularNovoSaldo(0.04);

        contaPop.depositarSaldo(1300);
        contaEspec.depositarSaldo(1290);

        contaPop.printInformações();
        contaEspec.printInformações();
    }
}
