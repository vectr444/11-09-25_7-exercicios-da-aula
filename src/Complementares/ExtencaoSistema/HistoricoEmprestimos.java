package Complementares.ExtencaoSistema;

import ProjetoSection04.Usuario;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.util.stream.Collectors;

public class HistoricoEmprestimos {
    private Usuario usuario;
    private List<Emprestimo> emprestimos;
    private List<Multa> multas;

    // Construtor
    public HistoricoEmprestimos(Usuario usuario) {
        this.setUsuario(usuario);
        this.emprestimos = new ArrayList<>();
        this.multas = new ArrayList<>();
    }

    // Getters
    public Usuario getUsuario() {
        return usuario;
    }

    public List<Emprestimo> getEmprestimos() {
        return new ArrayList<>(emprestimos); // Retorna cópia para evitar modificação externa
    }

    public List<Multa> getMultas() {
        return new ArrayList<>(multas); // Retorna cópia para evitar modificação externa
    }

    // Setter com validação
    public void setUsuario(Usuario usuario) {
        if (usuario != null) {
            this.usuario = usuario;
        } else {
            throw new IllegalArgumentException("Usuário não pode ser nulo");
        }
    }

    // Métodos para gerenciar empréstimos
    public void adicionarEmprestimo(Emprestimo emprestimo) {
        if (emprestimo != null && emprestimo.getUsuario().equals(this.usuario)) {
            emprestimos.add(emprestimo);
            System.out.println("Empréstimo adicionado ao histórico: " + emprestimo.getLivro().getTitulo());
        } else {
            throw new IllegalArgumentException("Empréstimo inválido ou não pertence a este usuário");
        }
    }

    public void adicionarMulta(Multa multa) {
        if (multa != null && multa.getUsuario().equals(this.usuario)) {
            multas.add(multa);
            System.out.println("Multa adicionada ao histórico: R$ " + String.format("%.2f", multa.getValor()));
        } else {
            throw new IllegalArgumentException("Multa inválida ou não pertence a este usuário");
        }
    }

    // Métodos para consultar empréstimos
    public List<Emprestimo> getEmprestimosAtivos() {
        return emprestimos.stream()
                .filter(emprestimo -> !emprestimo.isDevolvido())
                .collect(Collectors.toList());
    }

    public List<Emprestimo> getEmprestimosDevolvidos() {
        return emprestimos.stream()
                .filter(Emprestimo::isDevolvido)
                .collect(Collectors.toList());
    }

    public List<Emprestimo> getEmprestimosAtrasados() {
        return emprestimos.stream()
                .filter(Emprestimo::isAtrasado)
                .collect(Collectors.toList());
    }

    public List<Emprestimo> getEmprestimosVencidos() {
        return emprestimos.stream()
                .filter(Emprestimo::isVencido)
                .collect(Collectors.toList());
    }

    // Métodos para consultar multas
    public List<Multa> getMultasPendentes() {
        return multas.stream()
                .filter(multa -> !multa.isPaga())
                .collect(Collectors.toList());
    }

    public List<Multa> getMultasPagas() {
        return multas.stream()
                .filter(Multa::isPaga)
                .collect(Collectors.toList());
    }

    public List<Multa> getMultasVencidas() {
        return multas.stream()
                .filter(Multa::isVencida)
                .collect(Collectors.toList());
    }

    // Métodos para estatísticas
    public int getTotalEmprestimos() {
        return emprestimos.size();
    }

    public int getTotalEmprestimosAtivos() {
        return getEmprestimosAtivos().size();
    }

    public int getTotalEmprestimosDevolvidos() {
        return getEmprestimosDevolvidos().size();
    }

    public int getTotalMultas() {
        return multas.size();
    }

    public int getTotalMultasPendentes() {
        return getMultasPendentes().size();
    }

    public double getValorTotalMultasPendentes() {
        return getMultasPendentes().stream()
                .mapToDouble(Multa::getValorComJuros)
                .sum();
    }

    public double getValorTotalMultasPagas() {
        return getMultasPagas().stream()
                .mapToDouble(Multa::getValor)
                .sum();
    }

    // Métodos para verificar status do usuário
    public boolean temEmprestimosAtrasados() {
        return !getEmprestimosAtrasados().isEmpty();
    }

    public boolean temMultasPendentes() {
        return !getMultasPendentes().isEmpty();
    }

    public boolean podeEmprestar() {
        return !temEmprestimosAtrasados() && !temMultasPendentes();
    }

    public int getQuantidadeEmprestimosAtrasados() {
        return getEmprestimosAtrasados().size();
    }

    public int getQuantidadeMultasPendentes() {
        return getMultasPendentes().size();
    }

    // Métodos para listar informações
    public void listarEmprestimosAtivos() {
        System.out.println("\n=== Empréstimos Ativos de " + usuario.getNome() + " ===");
        List<Emprestimo> ativos = getEmprestimosAtivos();
        if (ativos.isEmpty()) {
            System.out.println("Nenhum empréstimo ativo.");
        } else {
            ativos.forEach(emprestimo -> System.out.println(emprestimo.obterInformacoesCompletas()));
        }
    }

    public void listarEmprestimosDevolvidos() {
        System.out.println("\n=== Empréstimos Devolvidos de " + usuario.getNome() + " ===");
        List<Emprestimo> devolvidos = getEmprestimosDevolvidos();
        if (devolvidos.isEmpty()) {
            System.out.println("Nenhum empréstimo devolvido.");
        } else {
            devolvidos.forEach(emprestimo -> System.out.println(emprestimo.obterInformacoesCompletas()));
        }
    }

    public void listarMultasPendentes() {
        System.out.println("\n=== Multas Pendentes de " + usuario.getNome() + " ===");
        List<Multa> pendentes = getMultasPendentes();
        if (pendentes.isEmpty()) {
            System.out.println("Nenhuma multa pendente.");
        } else {
            pendentes.forEach(multa -> System.out.println(multa.obterInformacoesCompletas()));
        }
    }

    public void mostrarEstatisticas() {
        System.out.println("\n=== Estatísticas de " + usuario.getNome() + " ===");
        System.out.println("Total de empréstimos: " + getTotalEmprestimos());
        System.out.println("Empréstimos ativos: " + getTotalEmprestimosAtivos());
        System.out.println("Empréstimos devolvidos: " + getTotalEmprestimosDevolvidos());
        System.out.println("Empréstimos atrasados: " + getQuantidadeEmprestimosAtrasados());
        System.out.println("Total de multas: " + getTotalMultas());
        System.out.println("Multas pendentes: " + getQuantidadeMultasPendentes());
        System.out.println("Valor total multas pendentes: R$ " + String.format("%.2f", getValorTotalMultasPendentes()));
        System.out.println("Valor total multas pagas: R$ " + String.format("%.2f", getValorTotalMultasPagas()));
        System.out.println("Pode emprestar: " + (podeEmprestar() ? "Sim" : "Não"));
    }

    // Método para obter resumo do histórico
    public String obterResumo() {
        return String.format(
            "Histórico de %s: %d empréstimos (%d ativos, %d devolvidos), %d multas (%d pendentes)",
            usuario.getNome(),
            getTotalEmprestimos(),
            getTotalEmprestimosAtivos(),
            getTotalEmprestimosDevolvidos(),
            getTotalMultas(),
            getQuantidadeMultasPendentes()
        );
    }

    @Override
    public String toString() {
        return String.format("HistoricoEmprestimos{usuario='%s', totalEmprestimos=%d, totalMultas=%d}",
                           usuario.getNome(), getTotalEmprestimos(), getTotalMultas());
    }
}
