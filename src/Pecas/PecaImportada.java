package Pecas;

public class PecaImportada extends Peca{
    protected float taxaFrete;
    protected float taxaImportacao;
    public PecaImportada(String nome, float custo, float lucro, float taxaFrete, float taxaBlusinha){
        super(nome, custo, lucro);
        this.taxaFrete = taxaFrete;
        this.taxaImportacao = taxaBlusinha;
    }
    @Override
    public float calcularPreco(){
        float precoOg = super.calcularPreco();
        float preco  = (precoOg*this.taxaFrete) + (precoOg*this.taxaImportacao) + precoOg;
        setPreco(preco);
        return preco;
    }
}
