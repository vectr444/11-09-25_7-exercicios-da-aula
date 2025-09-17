package ProjetoSection04;

public class Professor extends Usuario {
    private String departamento;

    // Construtor
    public Professor(String nome, String email, String id, String departamento) {
        super(nome, email, id);
        this.setDepartamento(departamento);
    }

    // Implementação do método abstrato
    @Override
    public int getLimiteEmprestimos() {
        return 10; // Professores podem pegar 10 livros
    }

    @Override
    public String getTipoUsuario() {
        return "Professor";
    }

    // Getter e Setter específico
    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        if (departamento != null && !departamento.trim().isEmpty()) {
            this.departamento = departamento.trim();
        } else {
            throw new IllegalArgumentException("Departamento não pode ser nulo ou vazio");
        }
    }

    // Método específico do professor
    public void lecionar() {
        System.out.println("Prof. " + nome + " está lecionando no departamento de " + departamento);
    }

    // Método para verificar se é professor titular (assumindo que tem "Titular" no nome)
    public boolean isTitular() {
        return nome.toUpperCase().contains("TITULAR") || 
               nome.toUpperCase().contains("DR.") ||
               nome.toUpperCase().contains("PROF. DR.");
    }

    // Método para obter limite especial para professores titulares
    public int getLimiteEspecial() {
        return isTitular() ? 15 : getLimiteEmprestimos();
    }

    @Override
    public String toString() {
        return String.format("Professor{id='%s', nome='%s', departamento='%s', limite=%d}",
                           id, nome, departamento, getLimiteEmprestimos());
    }
}
