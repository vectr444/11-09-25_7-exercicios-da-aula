package ProjetoSection04;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

import Complementares.ExtencaoSistema.Emprestimo;
import Complementares.ExtencaoSistema.HistoricoEmprestimos;
import Complementares.ExtencaoSistema.Multa;

import java.time.LocalDate;

public class Biblioteca {
    private String nome;
    private List<Livro> acervo;
    private List<Usuario> usuarios;
    private List<Emprestimo> emprestimos;
    private List<Multa> multas;
    private Map<Usuario, HistoricoEmprestimos> historicos;

    // Construtor
    public Biblioteca(String nome) {
        this.setNome(nome);
        this.acervo = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
        this.multas = new ArrayList<>();
        this.historicos = new HashMap<>();
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public List<Livro> getAcervo() {
        return new ArrayList<>(acervo); // Retorna cópia para evitar modificação externa
    }

    public List<Usuario> getUsuarios() {
        return new ArrayList<>(usuarios); // Retorna cópia para evitar modificação externa
    }

    public List<Emprestimo> getEmprestimos() {
        return new ArrayList<>(emprestimos);
    }

    public List<Multa> getMultas() {
        return new ArrayList<>(multas);
    }

    public Map<Usuario, HistoricoEmprestimos> getHistoricos() {
        return new HashMap<>(historicos);
    }

    // Setter com validação
    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome.trim();
        } else {
            throw new IllegalArgumentException("Nome da biblioteca não pode ser nulo ou vazio");
        }
    }

    // Métodos para gerenciar livros
    public void adicionarLivro(Livro livro) {
        if (livro != null) {
            acervo.add(livro);
            System.out.println("Livro adicionado ao acervo: " + livro.getTitulo());
        } else {
            throw new IllegalArgumentException("Livro não pode ser nulo");
        }
    }

    public void removerLivro(Livro livro) {
        if (acervo.remove(livro)) {
            System.out.println("Livro removido do acervo: " + livro.getTitulo());
        } else {
            System.out.println("Livro não encontrado no acervo: " + livro.getTitulo());
        }
    }

    public Livro buscarLivroPorTitulo(String titulo) {
        for (Livro livro : acervo) {
            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }
        return null;
    }

    public Livro buscarLivroPorIsbn(String isbn) {
        for (Livro livro : acervo) {
            if (livro.getIsbn().equals(isbn)) {
                return livro;
            }
        }
        return null;
    }

    // Métodos para gerenciar usuários
    public void cadastrarUsuario(Usuario usuario) {
        if (usuario != null) {
            usuarios.add(usuario);
            System.out.println("Usuário cadastrado: " + usuario.getNome());
        } else {
            throw new IllegalArgumentException("Usuário não pode ser nulo");
        }
    }

    public void removerUsuario(Usuario usuario) {
        if (usuarios.remove(usuario)) {
            System.out.println("Usuário removido: " + usuario.getNome());
        } else {
            System.out.println("Usuário não encontrado: " + usuario.getNome());
        }
    }

    public Usuario buscarUsuarioPorId(String id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId().equals(id)) {
                return usuario;
            }
        }
        return null;
    }

    // Métodos para listar informações
    public void listarLivrosDisponiveis() {
        System.out.println("\n=== Livros Disponíveis ===");
        boolean temDisponiveis = false;
        for (Livro livro : acervo) {
            if (livro.isDisponivel()) {
                System.out.println(livro.obterInformacoesCompletas());
                temDisponiveis = true;
            }
        }
        if (!temDisponiveis) {
            System.out.println("Nenhum livro disponível no momento.");
        }
    }

    public void listarTodosOsLivros() {
        System.out.println("\n=== Todos os Livros do Acervo ===");
        if (acervo.isEmpty()) {
            System.out.println("Acervo vazio.");
        } else {
            for (Livro livro : acervo) {
                System.out.println(livro.obterInformacoesCompletas());
            }
        }
    }

    public void listarUsuarios() {
        System.out.println("\n=== Usuários Cadastrados ===");
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
        } else {
            for (Usuario usuario : usuarios) {
                System.out.println(usuario.obterInformacoes());
            }
        }
    }

    // Demonstra polimorfismo - funciona para qualquer tipo de usuário
    public void mostrarLimiteUsuario(Usuario usuario) {
        if (usuario != null) {
            System.out.println(usuario.getNome() + " pode emprestar até " +
                             usuario.getLimiteEmprestimos() + " livros");
        }
    }

    // Método para processar empréstimo
    public void processarEmprestimo(Usuario usuario, Livro livro) {
        if (usuario == null || livro == null) {
            System.out.println("Usuário ou livro inválido para empréstimo.");
            return;
        }

        if (!acervo.contains(livro)) {
            System.out.println("Livro não pertence ao acervo desta biblioteca.");
            return;
        }

        if (!usuarios.contains(usuario)) {
            System.out.println("Usuário não está cadastrado nesta biblioteca.");
            return;
        }

        if (livro.isDisponivel()) {
            livro.emprestar();
            System.out.println("Empréstimo realizado com sucesso para " + usuario.getNome());
        } else {
            System.out.println("Livro não está disponível para empréstimo.");
        }
    }

    // Método para processar devolução
    public void processarDevolucao(Livro livro) {
        if (livro != null && acervo.contains(livro)) {
            livro.devolver();
        } else {
            System.out.println("Livro não pertence ao acervo desta biblioteca.");
        }
    }

    // Métodos para estatísticas
    public int getTotalLivros() {
        return acervo.size();
    }

    public int getTotalUsuarios() {
        return usuarios.size();
    }

    public int getLivrosDisponiveis() {
        int contador = 0;
        for (Livro livro : acervo) {
            if (livro.isDisponivel()) {
                contador++;
            }
        }
        return contador;
    }

    public int getLivrosEmprestados() {
        return getTotalLivros() - getLivrosDisponiveis();
    }

    public void mostrarEstatisticas() {
        System.out.println("\n=== Estatísticas da Biblioteca ===");
        System.out.println("Total de livros: " + getTotalLivros());
        System.out.println("Livros disponíveis: " + getLivrosDisponiveis());
        System.out.println("Livros emprestados: " + getLivrosEmprestados());
        System.out.println("Total de usuários: " + getTotalUsuarios());
    }

    @Override
    public String toString() {
        return String.format("Biblioteca{nome='%s', totalLivros=%d, totalUsuarios=%d}",
                           nome, getTotalLivros(), getTotalUsuarios());
    }
}
