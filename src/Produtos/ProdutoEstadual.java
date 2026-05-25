package Produtos;

public class ProdutoEstadual extends Produto {
    protected double imposto = 0.10;

    public ProdutoEstadual(String descricao, double valor) {
        super(descricao, valor);
    }

    public double getImposto() {
        return imposto;
    }

    @Override
    public double calcularValorFinal() {
        double valorFinal = getValor() * (1 + imposto);
        return valorFinal;
    }

    @Override
    public void exibir() {
        System.out.printf("Descrição: %s%nValor Original: %.2f%nImposto: %.2f%%%nValor Final: %.2f%n%n",
            getDescricao(), getValor(), imposto * 100, calcularValorFinal());
    }
}
