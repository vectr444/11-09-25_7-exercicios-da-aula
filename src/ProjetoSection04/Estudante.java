package ProjetoSection04;

public class Estudante extends Usuario {
    private String curso;

    // Construtor
    public Estudante(String nome, String email, String id, String curso) {
        super(nome, email, id);
        this.setCurso(curso);
    }

    // Implementação do método abstrato
    @Override
    public int getLimiteEmprestimos() {
        return 3; // Estudantes podem pegar 3 livros
    }

    @Override
    public String getTipoUsuario() {
        return "Estudante";
    }

    // Getter e Setter específico
    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        if (curso != null && !curso.trim().isEmpty()) {
            this.curso = curso.trim();
        } else {
            throw new IllegalArgumentException("Curso não pode ser nulo ou vazio");
        }
    }

    // Método específico do estudante
    public void estudar() {
        System.out.println(nome + " está estudando no curso de " + curso);
    }

    // Método para verificar se é estudante de graduação (assumindo que graduação tem código específico)
    public boolean isGraduacao() {
        return curso.toUpperCase().contains("GRAD") || 
               curso.toUpperCase().contains("BACHARELADO") ||
               curso.toUpperCase().contains("LICENCIATURA");
    }

    @Override
    public String toString() {
        return String.format("Estudante{id='%s', nome='%s', curso='%s', limite=%d}",
                           id, nome, curso, getLimiteEmprestimos());
    }
}
