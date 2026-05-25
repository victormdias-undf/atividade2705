package Produtos;

public class App {
    public static void main(String[] args) {
        ProdutoEstadual produtoEstadual = new ProdutoEstadual("Arroz 5kg", 25.00);
        ProdutoNacional produtoNacional = new ProdutoNacional("Notebook", 3000.00);
        ProdutoImportado produtoImportado = new ProdutoImportado("iPhone 15", 5000.00);

        produtoEstadual.exibir();
        produtoNacional.exibir();
        produtoImportado.exibir();
    }
}
