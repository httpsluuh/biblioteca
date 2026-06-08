public class livro {
    private String nome;
    private String autor;
    private boolean disponivel;

    public livro(String nome, String autor) {
        this.nome = nome;
        this.autor = autor;
        this.disponivel = true;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public boolean isDisponivel() {
        return disponivel;
    }
    public void emprestarLivro() {
        if (this.disponivel) {
            this.disponivel = false;
            System.out.println("Livro '" + this.nome + "'o livro foi emprestado com sucesso!");
        } else {
            System.out.println("Livro '" + this.nome + "'o livro não está disponível.");
        }
    }

    public void devolverLivro() {
        if (!this.disponivel) {
            this.disponivel = true;
            System.out.println("Livro '" + this.nome + "' devolvido com sucesso.");
        } else {
            System.out.println("Livro '" + this.nome + "' já está na biblioteca.");
        }
    }
    public void mostrarInfo() {
        String status = disponivel ? "Disponível" : "Emprestado";
        System.out.println("Livro: " + nome + " | Autor: " + autor + " | Status: " + status);
    }
}
