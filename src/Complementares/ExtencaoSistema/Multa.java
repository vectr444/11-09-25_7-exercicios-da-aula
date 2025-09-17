package Complementares.ExtencaoSistema;

import ProjetoSection04.Usuario;
import java.time.LocalDate;

public class Multa {
    private Usuario usuario;
    private double valor;
    private LocalDate dataAplicacao;
    private LocalDate dataVencimento;
    private boolean paga;
    private String motivo;
    private int diasAtraso;

    // Construtor
    public Multa(Usuario usuario, double valor, int diasAtraso, String motivo) {
        this.setUsuario(usuario);
        this.setValor(valor);
        this.setDiasAtraso(diasAtraso);
        this.setMotivo(motivo);
        this.dataAplicacao = LocalDate.now();
        this.dataVencimento = dataAplicacao.plusDays(30); // 30 dias para pagar
        this.paga = false;
    }

    // Construtor com data específica (para testes)
    public Multa(Usuario usuario, double valor, int diasAtraso, String motivo, LocalDate dataAplicacao) {
        this.setUsuario(usuario);
        this.setValor(valor);
        this.setDiasAtraso(diasAtraso);
        this.setMotivo(motivo);
        this.dataAplicacao = dataAplicacao;
        this.dataVencimento = dataAplicacao.plusDays(30);
        this.paga = false;
    }

    // Getters e Setters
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

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        if (valor >= 0) {
            this.valor = valor;
        } else {
            throw new IllegalArgumentException("Valor da multa não pode ser negativo");
        }
    }

    public LocalDate getDataAplicacao() {
        return dataAplicacao;
    }

    public LocalDate getDataVencimento() {
        return dataVencimento;
    }

    public boolean isPaga() {
        return paga;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        if (motivo != null && !motivo.trim().isEmpty()) {
            this.motivo = motivo.trim();
        } else {
            throw new IllegalArgumentException("Motivo não pode ser nulo ou vazio");
        }
    }

    public int getDiasAtraso() {
        return diasAtraso;
    }

    public void setDiasAtraso(int diasAtraso) {
        if (diasAtraso >= 0) {
            this.diasAtraso = diasAtraso;
        } else {
            throw new IllegalArgumentException("Dias de atraso não podem ser negativos");
        }
    }

    // Métodos de comportamento
    public void pagar() {
        if (!paga) {
            this.paga = true;
            System.out.println("Multa paga: R$ " + String.format("%.2f", valor) + " por " + usuario.getNome());
        } else {
            System.out.println("Multa já foi paga");
        }
    }

    public void pagar(double valorPago) {
        if (!paga) {
            if (valorPago >= valor) {
                this.paga = true;
                double troco = valorPago - valor;
                System.out.println("Multa paga: R$ " + String.format("%.2f", valor) + 
                                 " por " + usuario.getNome());
                if (troco > 0) {
                    System.out.println("Troco: R$ " + String.format("%.2f", troco));
                }
            } else {
                System.out.println("Valor insuficiente. Multa: R$ " + String.format("%.2f", valor) + 
                                 ", Pago: R$ " + String.format("%.2f", valorPago));
            }
        } else {
            System.out.println("Multa já foi paga");
        }
    }

    // Métodos para verificar status
    public boolean isVencida() {
        return !paga && LocalDate.now().isAfter(dataVencimento);
    }

    public int getDiasVencida() {
        if (isVencida()) {
            return (int) java.time.temporal.ChronoUnit.DAYS.between(dataVencimento, LocalDate.now());
        }
        return 0;
    }

    public double getValorComJuros() {
        if (isVencida()) {
            double juros = valor * 0.02 * getDiasVencida(); // 2% ao dia
            return valor + juros;
        }
        return valor;
    }

    public String getStatus() {
        if (paga) {
            return "Paga";
        } else if (isVencida()) {
            return "Vencida (" + getDiasVencida() + " dias)";
        } else {
            return "Pendente";
        }
    }

    // Método para calcular multa baseada no atraso
    public static double calcularMultaPorAtraso(int diasAtraso, String tipoUsuario) {
        double multaBase = 2.0; // R$ 2,00 por dia
        
        // Ajuste por tipo de usuário
        switch (tipoUsuario.toLowerCase()) {
            case "estudante":
                multaBase = 1.5; // R$ 1,50 por dia
                break;
            case "professor":
                multaBase = 3.0; // R$ 3,00 por dia
                break;
            default:
                multaBase = 2.0;
        }
        
        return multaBase * diasAtraso;
    }

    // Método para obter informações completas
    public String obterInformacoesCompletas() {
        return String.format(
            "Multa: R$ %.2f | Usuário: %s | Motivo: %s | Aplicada: %s | Status: %s",
            getValorComJuros(),
            usuario.getNome(),
            motivo,
            dataAplicacao.toString(),
            getStatus()
        );
    }

    @Override
    public String toString() {
        return String.format("Multa{usuario='%s', valor=R$ %.2f, status='%s'}",
                           usuario.getNome(), getValorComJuros(), getStatus());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Multa multa = (Multa) obj;
        return usuario.equals(multa.usuario) && 
               dataAplicacao.equals(multa.dataAplicacao) &&
               motivo.equals(multa.motivo);
    }

    @Override
    public int hashCode() {
        return usuario.hashCode() + dataAplicacao.hashCode() + motivo.hashCode();
    }
}
