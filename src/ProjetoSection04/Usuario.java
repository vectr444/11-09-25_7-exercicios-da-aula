package ProjetoSection04;

public abstract class Usuario {
    protected String nome;
    protected String email;
    protected String id;

    // Construtor
    public Usuario(String nome, String email, String id) {
        this.setNome(nome);
        this.setEmail(email);
        this.setId(id);
    }

    // Método abstrato - cada tipo de usuário tem limite diferente
    public abstract int getLimiteEmprestimos();

    // Método para obter tipo de usuário
    public abstract String getTipoUsuario();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome.trim();
        } else {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio");
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email != null && !email.trim().isEmpty() && email.contains("@")) {
            this.email = email.trim();
        } else {
            throw new IllegalArgumentException("Email deve ser válido e não pode ser nulo");
        }
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id != null && !id.trim().isEmpty()) {
            this.id = id.trim();
        } else {
            throw new IllegalArgumentException("ID não pode ser nulo ou vazio");
        }
    }

    // Método para verificar se o usuário pode emprestar mais livros
    public boolean podeEmprestar(int livrosAtuais) {
        return livrosAtuais < getLimiteEmprestimos();
    }

    // Método para obter informações do usuário
    public String obterInformacoes() {
        return String.format("ID: %s | Nome: %s | Email: %s | Tipo: %s | Limite: %d livros",
                           id, nome, email, getTipoUsuario(), getLimiteEmprestimos());
    }

    @Override
    public String toString() {
        return String.format("Usuario{id='%s', nome='%s', tipo='%s'}", 
                           id, nome, getTipoUsuario());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Usuario usuario = (Usuario) obj;
        return id.equals(usuario.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
