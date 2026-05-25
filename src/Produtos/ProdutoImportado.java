package Produtos;

public class ProdutoImportado extends Produto {
    protected double imposto = 0.10; // 10%
    protected double taxa = 0.05; // 5%
    protected double taxaImportacao = 0.05; // 5%

    public ProdutoImportado(String descricao, double valor) {
        super(descricao, valor);
    }

    public double getImposto() {
        return imposto;
    }

    public double getTaxa() {
        return taxa;
    }

    public double getTaxaImportacao() {
        return taxaImportacao;
    }

    @Override
    public double calcularValorFinal() {
        double valorComImposto = getValor() * (1 + imposto);
        double valorComTaxa = valorComImposto * (1 + taxa);
        double valorFinal = valorComTaxa * (1 + taxaImportacao);
        return valorFinal;
    }

    @Override
    public void exibir() {
        System.out.printf("Descrição: %s%nValor Original: %.2f%nImposto: %.2f%%%nTaxa: %.2f%%%nTaxa de Importação: %.2f%%%nValor Final: %.2f%n%n",
            getDescricao(), getValor(), imposto * 100, taxa * 100, taxaImportacao * 100, calcularValorFinal());
    }
}
