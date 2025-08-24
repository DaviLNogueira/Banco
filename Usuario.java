package banco;

public class Usuario implements RegistravelEmArquivo {

    private String cpf;
    private String nome;

    public Usuario() {
    }

    public Usuario(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }


    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String gerarLinhaRegistro() {
        return cpf + ',' + nome;
    }
}