public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco();
        Cliente cliente1 =  new Cliente("12345678901","Icaro","98970999999","icaro.12@gmail.com");
        Cliente cliente2 = new Cliente("12345678902","Jose","98970123456","jose@gmail.com");

        Cliente cliente3 = new Cliente("","Paulo","","paulo@gmail.com");
        banco.getClientes().add(cliente3);


        banco.getClientes().add(cliente1);
        banco.getClientes().add(cliente2);

        Conta conta1 = new Conta(cliente1,5252,100,500);
        Conta conta2 = new Conta(cliente2,2525,200,0);

        banco.getContas().add(conta1);
        banco.getContas().add(conta2);

        conta1.depositar(500);
        IO.println("Saldo após o deposito: " + conta1.getSaldo());
        conta1.sacar(400);
        IO.println("Saldo após o saque: " + conta1.getSaldo());

        IO.println("\n------------------TRANSFERENCIA---------------");

       banco.transferir(5252,2525,100);
       IO.println("Saldo da conta1: "+conta1.getSaldo());
       IO.println("Saldo da conta2: "+conta2.getSaldo());
    }
}