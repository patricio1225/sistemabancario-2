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
            IO.println("Valor inválido");
            return;
        }
       saldo = saldo + valorsaldo;
        IO.println("\nDeposito  realizado com sucesso\n");
    }
    public void sacar(double valorsaldo) {
        if(valorsaldo <= 0){
            IO.println("O seu saldo é insuficiente para saque!");
            return;
        }
        if (valorsaldo > saldo){
            IO.println("Saldo insuficiente");
            return;
        }
        saldo = saldo - valorsaldo;
        IO.println("Saque  realizado com sucesso");
    }
}
