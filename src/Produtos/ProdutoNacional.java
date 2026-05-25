package Produtos;

public class ProdutoNacional extends Produto {
    protected double imposto = 0.10; // 10%
    protected double taxa = 0.05; // 5%

    public ProdutoNacional(String descricao, double valor) {
        super(descricao, valor);
    }

    public double getImposto() {
        return imposto;
    }

    public double getTaxa() {
        return taxa;
    }

    @Override
    public double calcularValorFinal() {
        double valorComImposto = getValor() * (1 + imposto);
        double valorFinal = valorComImposto * (1 + taxa);
        return valorFinal;
    }

    @Override
    public void exibir() {
        System.out.printf("Descrição: %s%nValor Original: %.2f%nImposto: %.2f%%%nTaxa: %.2f%%%nValor Final: %.2f%n%n",
            getDescricao(), getValor(), imposto * 100, taxa * 100, calcularValorFinal());
    }
}
