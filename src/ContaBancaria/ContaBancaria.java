package ContaBancaria;

public class ContaBancaria {
    protected String cliente;
    protected String numeroConta;
    protected double saldo;
    
    public ContaBancaria(String cliente, String numeroConta){
        this.cliente = cliente;
        this.numeroConta = numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    public String getCliente() {
        return cliente;
    }

    public String getNumeroConta() {
        return numeroConta;
    }
    
    public void sacarSaldo(double valor){
        if(this.saldo>=valor){
            double restante = this.saldo-valor;
            setSaldo(restante);
            System.out.printf("Saldo restante na conta: %.2f%n", restante); 
        }else{
            System.out.println("Saldo indisponível"); 
        }
        
    }
    public void depositarSaldo(double valor){
        if(valor>0){
            
            System.out.printf("Valor do saldo atual: %.2f%n", (this.saldo+valor));
            setSaldo(this.saldo + valor);
        }else{
            System.out.println("Valor inválido");
        } 
    }
    public void printInformações(){
        System.out.printf("Cliente: %s%nNúmero Conta: %s%nSaldo: %.2f%n",
            getCliente(),
            getNumeroConta(),
            getSaldo());
    }
}