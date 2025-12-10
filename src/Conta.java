public class Conta {
    private Cliente cliente;
    private int numero;
    private int agencia;
    private double saldo;

    public Conta(Cliente cliente, int numero, int agencia, double saldo) {
        this.cliente = cliente;
        this.numero = numero;
        this.agencia = agencia;
        this.saldo = saldo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public int getNumero() {
        return numero;
    }

    public int getAgencia() {
        return agencia;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public void depositar(double valorsaldo) {
        if(valorsaldo <= 0){
            System.out.println("Saldo insuficiente");
            return;
        }
       saldo = saldo + valorsaldo;
        System.out.println("Deposito  realizado com sucesso");
    }
    public void sacar(double valorsaldo) {
        if(valorsaldo <= 0){
            System.out.println("O seu saldo é insuficiente para saque!");
            return;
        }
        if (valorsaldo > saldo){
            System.out.println("Saldo insuficiente");
            return;
        }
        saldo = saldo - valorsaldo;
        System.out.println("Saque  realizado com sucesso");
    }
}
