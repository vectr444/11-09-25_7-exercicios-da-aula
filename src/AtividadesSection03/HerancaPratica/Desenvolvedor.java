package AtividadesSection03.HerancaPratica;

public class Desenvolvedor extends Funcionario {
    private String linguagemPrincipal;
    private int projetosConcluidos;

    // Construtor
    public Desenvolvedor(String nome, String cpf, double salarioBase, int anosExperiencia, 
                        String linguagemPrincipal, int projetosConcluidos) {
        super(nome, cpf, salarioBase, anosExperiencia);
        this.setLinguagemPrincipal(linguagemPrincipal);
        this.setProjetosConcluidos(projetosConcluidos);
    }

    // Getters e Setters específicos
    public String getLinguagemPrincipal() {
        return linguagemPrincipal;
    }

    public void setLinguagemPrincipal(String linguagemPrincipal) {
        if (linguagemPrincipal != null && !linguagemPrincipal.trim().isEmpty()) {
            this.linguagemPrincipal = linguagemPrincipal.trim();
        } else {
            throw new IllegalArgumentException("Linguagem principal não pode ser nula ou vazia");
        }
    }

    public int getProjetosConcluidos() {
        return projetosConcluidos;
    }

    public void setProjetosConcluidos(int projetosConcluidos) {
        if (projetosConcluidos >= 0) {
            this.projetosConcluidos = projetosConcluidos;
        } else {
            throw new IllegalArgumentException("Número de projetos não pode ser negativo");
        }
    }

    // Implementação do método abstrato calcularSalario
    @Override
    public double calcularSalario() {
        double salario = salarioBase;
        
        // Bônus por experiência
        salario += calcularBonusExperiencia();
        
        // Bônus por projetos concluídos (R$ 500 por projeto)
        salario += projetosConcluidos * 500;
        
        // Bônus por linguagem (Java, Python, C++ têm bônus maior)
        if (linguagemPrincipal.equalsIgnoreCase("Java") || 
            linguagemPrincipal.equalsIgnoreCase("Python") || 
            linguagemPrincipal.equalsIgnoreCase("C++")) {
            salario += salarioBase * 0.1; // 10% de bônus
        }
        
        return salario;
    }

    // Método específico do desenvolvedor
    public void desenvolverProjeto() {
        System.out.println(nome + " está desenvolvendo um projeto em " + linguagemPrincipal);
    }

    @Override
    public String toString() {
        return String.format("Desenvolvedor [%s, Linguagem: %s, Projetos: %d, Salário Final: R$ %.2f]",
                           super.toString(), linguagemPrincipal, projetosConcluidos, calcularSalario());
    }
}
