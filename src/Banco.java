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
        for (Cliente c : Clientes) {
            if(c.getCpf() == cpf) {
                return c;
            }
        }
        return null;
    }

    public Conta buscarConta(int numero, int agencia) {
        for(Conta c : contas) {
            if(c.getNumero() == numero && c.getAgencia() == agencia) {
                return c;
            }
        }
        return null;
    }
    public void transferir(int numeroOrigem, int numeroDestino, double valor) {
        Conta origem = null;
        Conta destino = null;
        for(Conta c : contas) {
            if(c.getNumero() ==numeroOrigem){
                origem = c;
            }
            if(c.getNumero() == numeroDestino){
                destino = c;
            }
        }
        if(origem == null){
            IO.println("Conta não encontrada");
            return;
        }
        if(destino == null){
            IO.println("Conta não encontrada");
            return;
        }
        if(valor <=0){
            IO.println("Valor invalido");
            return;
        }
        if(origem.getSaldo() < valor){
            IO.println("Saldo insuficiente");
            return;
        }
        origem.setSaldo(origem.getSaldo()-valor);
        destino.setSaldo(destino.getSaldo()+valor);

        IO.println("Transferencia realizada com sucesso");
    }
}
