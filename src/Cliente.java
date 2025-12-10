public class Cliente {
    private String cpf;
    private String nome;
    private String telefone;
    private String email;
    Cliente(String cpf, String nome, String telefone, String email) {
        if(cpf == null || cpf == ""){
            System.out.println("CPF invalido");
            return;
        }
        if(telefone == null || telefone == ""){
            System.out.println("Telefone invalido");
            return;
        }
        this.cpf = cpf;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setCpf(String cpf) {
        if(cpf == null || cpf == ""){
            System.out.println("CPF invalido");
            return;
        }
        this.cpf = cpf;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTelefone(String telefone) {
        if(telefone == null || telefone == ""){
            System.out.println("Telefone invalido");
            return;
        }
        this.telefone = telefone;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
