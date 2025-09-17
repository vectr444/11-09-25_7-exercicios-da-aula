package ProjetoSection04;

public class TesteBiblioteca {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE BIBLIOTECA - DEMONSTRAÇÃO COMPLETA ===\n");

        // Criando biblioteca
        Biblioteca biblioteca = new Biblioteca("Biblioteca SENAI");

        // Criando livros
        Livro livro1 = new Livro("Clean Code", "Robert Martin", "978-0132350884", 2008);
        Livro livro2 = new Livro("Design Patterns", "Gang of Four", "978-0201633610", 1994);
        Livro livro3 = new Livro("Java: Como Programar", "Deitel & Deitel", "978-0134448237", 2017);
        Livro livro4 = new Livro("Algoritmos e Estruturas de Dados", "Niklaus Wirth", "978-0130220057", 1985);

        // Adicionando livros ao acervo
        System.out.println("=== ADICIONANDO LIVROS ===");
        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);
        biblioteca.adicionarLivro(livro4);

        // Criando usuários (demonstração de polimorfismo)
        System.out.println("\n=== CADASTRANDO USUÁRIOS ===");
        Usuario estudante1 = new Estudante("Ana Silva", "ana@email.com", "E001", "ADS");
        Usuario estudante2 = new Estudante("Carlos Santos", "carlos@email.com", "E002", "Engenharia de Software");
        Usuario professor1 = new Professor("Dr. João Oliveira", "joao@email.com", "P001", "TI");
        Usuario professor2 = new Professor("Prof. Maria Costa", "maria@email.com", "P002", "Ciência da Computação");

        // Cadastrando usuários
        biblioteca.cadastrarUsuario(estudante1);
        biblioteca.cadastrarUsuario(estudante2);
        biblioteca.cadastrarUsuario(professor1);
        biblioteca.cadastrarUsuario(professor2);

        // Testando polimorfismo - limite de empréstimos
        System.out.println("\n=== DEMONSTRAÇÃO DE POLIMORFISMO ===");
        System.out.println("Limites de empréstimo (polimorfismo):");
        biblioteca.mostrarLimiteUsuario(estudante1); // 3 livros
        biblioteca.mostrarLimiteUsuario(professor1); // 10 livros

        // Listando todos os livros
        biblioteca.listarTodosOsLivros();

        // Testando empréstimos
        System.out.println("\n=== TESTANDO EMPRÉSTIMOS ===");
        biblioteca.processarEmprestimo(estudante1, livro1);
        biblioteca.processarEmprestimo(professor1, livro2);
        biblioteca.processarEmprestimo(estudante2, livro3);

        // Tentativa de emprestar livro já emprestado
        System.out.println("\nTentativa de emprestar livro já emprestado:");
        biblioteca.processarEmprestimo(estudante2, livro1);

        // Listando livros disponíveis após empréstimos
        biblioteca.listarLivrosDisponiveis();

        // Testando devoluções
        System.out.println("\n=== TESTANDO DEVOLUÇÕES ===");
        biblioteca.processarDevolucao(livro1);
        biblioteca.processarDevolucao(livro2);

        // Listando livros disponíveis após devoluções
        biblioteca.listarLivrosDisponiveis();

        // Testando métodos específicos das classes filhas
        System.out.println("\n=== MÉTODOS ESPECÍFICOS ===");
        if (estudante1 instanceof Estudante) {
            Estudante estudante = (Estudante) estudante1;
            estudante.estudar();
            System.out.println("É graduação? " + estudante.isGraduacao());
        }

        if (professor1 instanceof Professor) {
            Professor professor = (Professor) professor1;
            professor.lecionar();
            System.out.println("É professor titular? " + professor.isTitular());
            System.out.println("Limite especial: " + professor.getLimiteEspecial() + " livros");
        }

        // Testando busca de livros
        System.out.println("\n=== TESTANDO BUSCA ===");
        Livro livroEncontrado = biblioteca.buscarLivroPorTitulo("Clean Code");
        if (livroEncontrado != null) {
            System.out.println("Livro encontrado: " + livroEncontrado.obterInformacoesCompletas());
        }

        Usuario usuarioEncontrado = biblioteca.buscarUsuarioPorId("E001");
        if (usuarioEncontrado != null) {
            System.out.println("Usuário encontrado: " + usuarioEncontrado.obterInformacoes());
        }

        // Testando validações
        System.out.println("\n=== TESTANDO VALIDAÇÕES ===");
        try {
            new Livro("", "Autor", "123", 2020); // Título vazio
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }

        try {
            new Estudante("Nome", "email-invalido", "ID", "Curso"); // Email inválido
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado: " + e.getMessage());
        }

        // Mostrando estatísticas finais
        biblioteca.mostrarEstatisticas();

        // Listando todos os usuários
        biblioteca.listarUsuarios();

        System.out.println("\n=== DEMONSTRAÇÃO CONCLUÍDA ===");
        System.out.println("Sistema de biblioteca funcionando perfeitamente!");
        System.out.println("Conceitos demonstrados:");
        System.out.println("- Encapsulamento (atributos privados, getters/setters)");
        System.out.println("- Herança (Usuario -> Estudante/Professor)");
        System.out.println("- Polimorfismo (método getLimiteEmprestimos())");
        System.out.println("- Abstração (classe Usuario abstrata)");
        System.out.println("- Validações e tratamento de erros");
        System.out.println("- Coleções e gerenciamento de dados");
    }
}
