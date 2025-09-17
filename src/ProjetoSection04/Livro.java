package ProjetoSection04;

public class Livro {
    // Atributos privados
    private String titulo;
    private String autor;
    private String isbn;
    private int anoPublicacao;
    private boolean disponivel;

    // Construtor
    public Livro(String titulo, String autor, String isbn, int anoPublicacao) {
        this.setTitulo(titulo);
        this.setAutor(autor);
        this.setIsbn(isbn);
        this.setAnoPublicacao(anoPublicacao);
        this.disponivel = true; // Livro disponível por padrão
    }

    // Getters e Setters com validação
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.trim().isEmpty()) {
            this.titulo = titulo.trim();
        } else {
            throw new IllegalArgumentException("Título não pode ser nulo ou vazio");
        }
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor != null && !autor.trim().isEmpty()) {
            this.autor = autor.trim();
        } else {
            throw new IllegalArgumentException("Autor não pode ser nulo ou vazio");
        }
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        if (isbn != null && !isbn.trim().isEmpty()) {
            this.isbn = isbn.trim();
        } else {
            throw new IllegalArgumentException("ISBN não pode ser nulo ou vazio");
        }
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        if (anoPublicacao > 0 && anoPublicacao <= 2025) {
            this.anoPublicacao = anoPublicacao;
        } else {
            throw new IllegalArgumentException("Ano de publicação deve estar entre 1 e 2025");
        }
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    // Métodos de comportamento
    public void emprestar() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Livro emprestado: " + titulo);
        } else {
            System.out.println("Livro não disponível: " + titulo);
        }
    }

    public void devolver() {
        if (!disponivel) {
            disponivel = true;
            System.out.println("Livro devolvido: " + titulo);
        } else {
            System.out.println("Livro já estava disponível: " + titulo);
        }
    }

    // Método para verificar se o livro é antigo (mais de 20 anos)
    public boolean isAntigo() {
        return (2025 - anoPublicacao) > 20;
    }

    // Método para obter informações completas do livro
    public String obterInformacoesCompletas() {
        return String.format("Título: %s | Autor: %s | ISBN: %s | Ano: %d | Disponível: %s",
                           titulo, autor, isbn, anoPublicacao, disponivel ? "Sim" : "Não");
    }

    @Override
    public String toString() {
        return String.format("Livro{titulo='%s', autor='%s', disponível=%s}",
                           titulo, autor, disponivel);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Livro livro = (Livro) obj;
        return isbn.equals(livro.isbn);
    }

    @Override
    public int hashCode() {
        return isbn.hashCode();
    }
}
