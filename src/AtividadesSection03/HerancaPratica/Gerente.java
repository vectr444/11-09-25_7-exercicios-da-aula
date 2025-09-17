package AtividadesSection03.HerancaPratica;

public class Gerente extends Funcionario {
    private String departamento;
    private int funcionariosGerenciados;
    private double bonusMeta;

    // Construtor
    public Gerente(String nome, String cpf, double salarioBase, int anosExperiencia, 
                  String departamento, int funcionariosGerenciados, double bonusMeta) {
        super(nome, cpf, salarioBase, anosExperiencia);
        this.setDepartamento(departamento);
        this.setFuncionariosGerenciados(funcionariosGerenciados);
        this.setBonusMeta(bonusMeta);
    }

    // Getters e Setters específicos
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

    public int getFuncionariosGerenciados() {
        return funcionariosGerenciados;
    }

    public void setFuncionariosGerenciados(int funcionariosGerenciados) {
        if (funcionariosGerenciados >= 0) {
            this.funcionariosGerenciados = funcionariosGerenciados;
        } else {
            throw new IllegalArgumentException("Número de funcionários não pode ser negativo");
        }
    }

    public double getBonusMeta() {
        return bonusMeta;
    }

    public void setBonusMeta(double bonusMeta) {
        if (bonusMeta >= 0) {
            this.bonusMeta = bonusMeta;
        } else {
            throw new IllegalArgumentException("Bônus de meta não pode ser negativo");
        }
    }

    // Implementação do método abstrato calcularSalario
    @Override
    public double calcularSalario() {
        double salario = salarioBase;
        
        // Bônus por experiência
        salario += calcularBonusExperiencia();
        
        // Bônus por gerenciar funcionários (R$ 200 por funcionário)
        salario += funcionariosGerenciados * 200;
        
        // Bônus de meta
        salario += bonusMeta;
        
        // Bônus adicional para gerentes sênior (5+ anos)
        if (anosExperiencia >= 5) {
            salario += salarioBase * 0.15; // 15% de bônus
        }
        
        return salario;
    }

    // Métodos específicos do gerente
    public void gerenciarEquipe() {
        System.out.println(nome + " está gerenciando " + funcionariosGerenciados + 
                          " funcionários do departamento " + departamento);
    }

    public void definirMeta(double novaMeta) {
        this.bonusMeta = novaMeta;
        System.out.println("Meta atualizada para R$ " + novaMeta);
    }

    @Override
    public String toString() {
        return String.format("Gerente [%s, Departamento: %s, Funcionários: %d, Bônus Meta: R$ %.2f, Salário Final: R$ %.2f]",
                           super.toString(), departamento, funcionariosGerenciados, bonusMeta, calcularSalario());
    }
}
