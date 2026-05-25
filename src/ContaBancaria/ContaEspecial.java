package ContaBancaria;

public class ContaEspecial extends ContaBancaria {
    protected double limite;
    protected double limiteOg;
    public ContaEspecial(String cliente, String numeroConta, double limite) {
        super(cliente, numeroConta);
        this.limiteOg = limite;
        this.limite = this.limiteOg;
    }
    public void setLimite(double limite) {
        this.limite = limite;
    }
    public double getLimite() {
        return limite;
    }
    @Override
    public void depositarSaldo(double valor){
        if(this.limite<this.limiteOg){
            valor -=this.limiteOg - this.limite;
            if(valor<0){
                System.out.printf("O depósito ainda não quitou a sua dívida, faltam: %.2f%n", (valor*-1));
                setLimite(this.limiteOg-(valor*-1));
            }else if(valor==0){
                System.out.println("O deposito quitou dívida, porém não adicionou ao saldo");
                setLimite(this.limiteOg);
            }else{
                setLimite(this.limiteOg);
                setSaldo(this.saldo+valor);
                System.out.printf("O saldo atual é: %.2f%n", getSaldo());
            }
        }else if(this.limite==this.limiteOg){
            setSaldo(this.saldo+valor);
            System.out.printf("O saldo atual é: %.2f%n", getSaldo());
        }
    }
    @Override
    public void sacarSaldo(double valor){
        if(valor<=this.limite+this.saldo){
            if(valor<=this.saldo){
                setSaldo(this.saldo-valor);
                System.out.printf("O saldo restante é: %.2f%n", getSaldo());
            }else{
                
                setLimite(limite-(valor-this.saldo));
                setSaldo(0);
                System.out.printf("O saldo inteiro foi gasto, e o limite restante é: %.2f%n", getLimite());
            }
        }else{
            System.out.println("O valor excede o limite e o saldo");
        }
    }
    @Override
    public void printInformações(){
        super.printInformações();
        System.out.printf("Limite: %.2f%n", this.limite);
    }
}
