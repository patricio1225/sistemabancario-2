import java.util.ArrayList;
import java.util.List;

public class Banco {
    List<Cliente> Clientes;
    List<Conta> contas;

    public Banco() {
        Clientes = new ArrayList<Cliente>();
        contas = new ArrayList<Conta>();
    }

    public List<Cliente> getClientes() {
        return Clientes;
    }

    public List<Conta> getContas() {
        return contas;
    }

    public void setContas(List<Conta> contas) {
        this.contas = contas;
    }

    public void setClientes(List<Cliente> clientes) {
        Clientes = clientes;
    }

    public Cliente buscarCliente(String cpf) {
        for (int i = 0; i < Clientes.size(); i++) {
            Cliente c = Clientes.get(i);
            if (c.getCpf() == cpf) {
                return c;
            }
        }
        return null;
    }

    public Conta buscarConta(int numero, int agencia) {
        for (int i = 0; i < contas.size(); i++) {
            Conta c = contas.get(i);
            if (c.getNumero() == numero && c.getAgencia() == agencia) {
                return c;
            }
        }
        return null;
    }

    public void transferir(int numeroOrigem, int numeroDestino, double valor) {
        Conta origem = buscarConta(numeroOrigem , numeroDestino);
        Conta destino = buscarConta(numeroDestino , numeroOrigem);

        if(origem == null){
            System.out.println("Conta não encontrada");
            return;
        }
        if(destino == null){
            System.out.println("Conta inexistente");
            return;
        }
        if(valor <= 0){
            System.out.println("Valor inválido!");
            return;
        }
        if(origem.getSaldo() < valor){
            System.out.println("Saldo insuficiente");
            return;
        }
        origem.setSaldo(origem.getSaldo() - valor);
        destino.setSaldo(destino.getSaldo() + valor);

        System.out.println("Transferencia realizada com sucesso!");
    }

}
