package Complementares.NovosUsuarios;

import ProjetoSection04.Usuario;

public class Funcionario extends Usuario {
    private String cargo;
    private String departamento;
    private double salario;
    private int anosServico;

    // Construtor
    public Funcionario(String nome, String email, String id, String cargo, 
                      String departamento, double salario, int anosServico) {
        super(nome, email, id);
        this.setCargo(cargo);
        this.setDepartamento(departamento);
        this.setSalario(salario);
        this.setAnosServico(anosServico);
    }

    // Implementação do método abstrato
    @Override
    public int getLimiteEmprestimos() {
        // Funcionários têm limite baseado no cargo e anos de serviço
        int limiteBase = 5; // Limite base para funcionários
        
        // Ajuste por cargo
        switch (cargo.toLowerCase()) {
            case "bibliotecário":
            case "bibliotecario":
                limiteBase = 8;
                break;
            case "coordenador":
                limiteBase = 7;
                break;
            case "diretor":
                limiteBase = 10;
                break;
            default:
                limiteBase = 5;
        }
        
        // Bônus por anos de serviço (1 livro extra a cada 5 anos)
        int bonusAnos = anosServico / 5;
        
        return limiteBase + bonusAnos;
    }

    @Override
    public String getTipoUsuario() {
        return "Funcionário";
    }

    // Getters e Setters específicos
    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        if (cargo != null && !cargo.trim().isEmpty()) {
            this.cargo = cargo.trim();
        } else {
            throw new IllegalArgumentException("Cargo não pode ser nulo ou vazio");
        }
    }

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

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario >= 0) {
            this.salario = salario;
        } else {
            throw new IllegalArgumentException("Salário não pode ser negativo");
        }
    }

    public int getAnosServico() {
        return anosServico;
    }

    public void setAnosServico(int anosServico) {
        if (anosServico >= 0) {
            this.anosServico = anosServico;
        } else {
            throw new IllegalArgumentException("Anos de serviço não podem ser negativos");
        }
    }

    // Métodos específicos do funcionário
    public void trabalhar() {
        System.out.println(nome + " está trabalhando como " + cargo + " no departamento " + departamento);
    }

    public void atenderUsuario() {
        System.out.println("Funcionário " + nome + " está atendendo usuários da biblioteca");
    }

    public boolean isBibliotecario() {
        return cargo.toLowerCase().contains("bibliotecário") || 
               cargo.toLowerCase().contains("bibliotecario");
    }

    public boolean isCoordenadorOuSuperior() {
        String cargoLower = cargo.toLowerCase();
        return cargoLower.contains("coordenador") || 
               cargoLower.contains("diretor") || 
               cargoLower.contains("gerente");
    }

    public double calcularSalarioComBonus() {
        double bonus = 0;
        
        // Bônus por anos de serviço (2% por ano)
        bonus += salario * (anosServico * 0.02);
        
        // Bônus por cargo
        if (isCoordenadorOuSuperior()) {
            bonus += salario * 0.1; // 10% de bônus
        }
        
        return salario + bonus;
    }

    public String obterInformacoesFuncionais() {
        return String.format("Cargo: %s | Departamento: %s | Salário: R$ %.2f | Anos de Serviço: %d",
                           cargo, departamento, salario, anosServico);
    }

    @Override
    public String toString() {
        return String.format("Funcionario{id='%s', nome='%s', cargo='%s', limite=%d}",
                           id, nome, cargo, getLimiteEmprestimos());
    }
}
