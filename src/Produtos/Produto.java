package Produtos;

public class Produto {
    protected String descricao;
    protected double valor;
    
    public Produto(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public double calcularValorFinal() {
        return valor;
    }

    public void exibir() {
        System.out.printf("Descrição: %s%nValor Original: %.2f%nValor Final: %.2f%n", 
            getDescricao(), getValor(), calcularValorFinal());
    }
}
