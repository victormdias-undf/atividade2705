package Pecas;

public class App {
    public static void main(String[] args) {
        //crítica aos preços de pc atualmente, fonte da mancer é ruim que nem parece ter custo, e a memória ram caríssima
        Peca Fonte = new Peca("Fonte da Mancer", 12, 500);
        PecaImportada Ram = new PecaImportada("Memória Ram", 1000, 2300, 0.3f, 1.2f);
        Fonte.exibir();
        Ram.exibir();
    }
}
