package AtividadesSection03.HerancaPratica;

public abstract class Funcionario {
    protected String nome;
    protected String cpf;
    protected double salarioBase;
    protected int anosExperiencia;

    // Construtor
    public Funcionario(String nome, String cpf, double salarioBase, int anosExperiencia) {
        this.setNome(nome);
        this.setCpf(cpf);
        this.setSalarioBase(salarioBase);
        this.setAnosExperiencia(anosExperiencia);
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public int getAnosExperiencia() {
        return anosExperiencia;
    }

    // Setters com validação
    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome.trim();
        } else {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio");
        }
    }

    public void setCpf(String cpf) {
        if (cpf != null && !cpf.trim().isEmpty()) {
            this.cpf = cpf.trim();
        } else {
            throw new IllegalArgumentException("CPF não pode ser nulo ou vazio");
        }
    }

    public void setSalarioBase(double salarioBase) {
        if (salarioBase > 0) {
            this.salarioBase = salarioBase;
        } else {
            throw new IllegalArgumentException("Salário base deve ser positivo");
        }
    }

    public void setAnosExperiencia(int anosExperiencia) {
        if (anosExperiencia >= 0) {
            this.anosExperiencia = anosExperiencia;
        } else {
            throw new IllegalArgumentException("Anos de experiência não podem ser negativos");
        }
    }

    // Método abstrato para calcular salário (será implementado pelas classes filhas)
    public abstract double calcularSalario();

    // Método para calcular bônus por experiência
    protected double calcularBonusExperiencia() {
        return salarioBase * (anosExperiencia * 0.02); // 2% por ano de experiência
    }

    @Override
    public String toString() {
        return String.format("Funcionário [Nome: %s, CPF: %s, Salário Base: R$ %.2f, Experiência: %d anos]",
                           nome, cpf, salarioBase, anosExperiencia);
    }
}
