package Pecas;

public class Peca {
    protected String nome;
    protected float custo;
    protected float lucro;
    protected float preco;
    public Peca(String nome, float custo, float lucro){
        this.nome=nome;
        this.custo = custo;
        this.lucro = lucro;

    }

    public float getCusto() {
        return custo;
    }

    public float getLucro() {
        return lucro;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }
    
    public float calcularPreco(){
        float preco = getCusto()+getLucro();
        setPreco(preco);
        return preco;

    }
    public void exibir(){
        System.out.printf("Nome: %s%nPreco: %.2f%n", this.nome, calcularPreco());
    }
}
