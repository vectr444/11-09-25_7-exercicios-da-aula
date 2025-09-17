package Complementares.ExtencaoSistema;

import ProjetoSection04.Livro;
import ProjetoSection04.Usuario;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucaoReal;
    private boolean devolvido;
    private int prazoDias;

    // Construtor
    public Emprestimo(Livro livro, Usuario usuario, int prazoDias) {
        this.setLivro(livro);
        this.setUsuario(usuario);
        this.setPrazoDias(prazoDias);
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucaoPrevista = dataEmprestimo.plusDays(prazoDias);
        this.devolvido = false;
        this.dataDevolucaoReal = null;
    }

    // Construtor com data específica (para testes)
    public Emprestimo(Livro livro, Usuario usuario, int prazoDias, LocalDate dataEmprestimo) {
        this.setLivro(livro);
        this.setUsuario(usuario);
        this.setPrazoDias(prazoDias);
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataEmprestimo.plusDays(prazoDias);
        this.devolvido = false;
        this.dataDevolucaoReal = null;
    }

    // Getters e Setters
    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        if (livro != null) {
            this.livro = livro;
        } else {
            throw new IllegalArgumentException("Livro não pode ser nulo");
        }
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        if (usuario != null) {
            this.usuario = usuario;
        } else {
            throw new IllegalArgumentException("Usuário não pode ser nulo");
        }
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    public LocalDate getDataDevolucaoReal() {
        return dataDevolucaoReal;
    }

    public boolean isDevolvido() {
        return devolvido;
    }

    public int getPrazoDias() {
        return prazoDias;
    }

    public void setPrazoDias(int prazoDias) {
        if (prazoDias > 0) {
            this.prazoDias = prazoDias;
        } else {
            throw new IllegalArgumentException("Prazo deve ser maior que zero");
        }
    }

    // Métodos de comportamento
    public void devolver() {
        if (!devolvido) {
            this.dataDevolucaoReal = LocalDate.now();
            this.devolvido = true;
            this.livro.devolver();
            System.out.println("Empréstimo devolvido: " + livro.getTitulo() + " por " + usuario.getNome());
        } else {
            System.out.println("Empréstimo já foi devolvido");
        }
    }

    public void devolver(LocalDate dataDevolucao) {
        if (!devolvido) {
            this.dataDevolucaoReal = dataDevolucao;
            this.devolvido = true;
            this.livro.devolver();
            System.out.println("Empréstimo devolvido: " + livro.getTitulo() + " por " + usuario.getNome());
        } else {
            System.out.println("Empréstimo já foi devolvido");
        }
    }

    // Métodos para verificar status
    public boolean isAtrasado() {
        if (devolvido) {
            return dataDevolucaoReal.isAfter(dataDevolucaoPrevista);
        } else {
            return LocalDate.now().isAfter(dataDevolucaoPrevista);
        }
    }

    public int getDiasAtraso() {
        if (isAtrasado()) {
            LocalDate dataReferencia = devolvido ? dataDevolucaoReal : LocalDate.now();
            return (int) ChronoUnit.DAYS.between(dataDevolucaoPrevista, dataReferencia);
        }
        return 0;
    }

    public int getDiasRestantes() {
        if (!devolvido) {
            LocalDate hoje = LocalDate.now();
            if (hoje.isAfter(dataDevolucaoPrevista)) {
                return 0; // Já venceu
            } else {
                return (int) ChronoUnit.DAYS.between(hoje, dataDevolucaoPrevista);
            }
        }
        return 0;
    }

    public boolean isVencido() {
        return !devolvido && LocalDate.now().isAfter(dataDevolucaoPrevista);
    }

    // Método para obter status do empréstimo
    public String getStatus() {
        if (devolvido) {
            if (isAtrasado()) {
                return "Devolvido com atraso (" + getDiasAtraso() + " dias)";
            } else {
                return "Devolvido no prazo";
            }
        } else if (isVencido()) {
            return "Vencido (" + getDiasAtraso() + " dias de atraso)";
        } else {
            return "Em dia (" + getDiasRestantes() + " dias restantes)";
        }
    }

    // Método para obter informações completas
    public String obterInformacoesCompletas() {
        return String.format(
            "Empréstimo: %s | Usuário: %s | Empréstimo: %s | Devolução Prevista: %s | Status: %s",
            livro.getTitulo(),
            usuario.getNome(),
            dataEmprestimo.toString(),
            dataDevolucaoPrevista.toString(),
            getStatus()
        );
    }

    @Override
    public String toString() {
        return String.format("Emprestimo{livro='%s', usuario='%s', status='%s'}",
                           livro.getTitulo(), usuario.getNome(), getStatus());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Emprestimo emprestimo = (Emprestimo) obj;
        return livro.equals(emprestimo.livro) && 
               usuario.equals(emprestimo.usuario) && 
               dataEmprestimo.equals(emprestimo.dataEmprestimo);
    }

    @Override
    public int hashCode() {
        return livro.hashCode() + usuario.hashCode() + dataEmprestimo.hashCode();
    }
}
