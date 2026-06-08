public class usuario {
    private String nome;
    private String cpf;

    public usuario(String nomeUsuario, String cpfUsuario) {
        nome = nomeUsuario;
        cpf = cpfUsuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String novoNome) {
        nome = novoNome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String novoCpf) {
        cpf = novoCpf;
    }

    public void mostrarNome() {
        System.out.println("Usuário: " + nome);
    }
}
