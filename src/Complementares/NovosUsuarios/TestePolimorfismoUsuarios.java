package Complementares.NovosUsuarios;

import ProjetoSection04.Usuario;
import ProjetoSection04.Estudante;
import ProjetoSection04.Professor;

public class TestePolimorfismoUsuarios {
    public static void main(String[] args) {
        System.out.println("=== TESTE DE POLIMORFISMO - TODOS OS TIPOS DE USUÁRIOS ===\n");

        // Criando usuários de todos os tipos
        Usuario estudante = new Estudante("Ana Silva", "ana@email.com", "E001", "ADS");
        Usuario professor = new Professor("Dr. João Oliveira", "joao@email.com", "P001", "TI");
        Usuario funcionario = new Funcionario("Maria Santos", "maria@email.com", "F001", 
                                            "Bibliotecária", "Biblioteca", 3500.0, 5);
        Usuario usuarioExterno = new UsuarioExterno("Carlos Costa", "carlos@email.com", "U001", 
                                                  "UFMG", "Pesquisador", "Inteligência Artificial", true);

        // Array de usuários para demonstrar polimorfismo
        Usuario[] todosUsuarios = {estudante, professor, funcionario, usuarioExterno};

        System.out.println("=== DEMONSTRAÇÃO DE POLIMORFISMO ===");
        System.out.println("Limites de empréstimo (polimorfismo):\n");
        
        for (Usuario usuario : todosUsuarios) {
            System.out.println("Nome: " + usuario.getNome());
            System.out.println("Tipo: " + usuario.getTipoUsuario());
            System.out.println("Limite: " + usuario.getLimiteEmprestimos() + " livros");
            System.out.println("Pode emprestar 2 livros? " + usuario.podeEmprestar(2));
            System.out.println("Pode emprestar 5 livros? " + usuario.podeEmprestar(5));
            System.out.println("Pode emprestar 10 livros? " + usuario.podeEmprestar(10));
            System.out.println("Informações: " + usuario.obterInformacoes());
            System.out.println("---");
        }

        System.out.println("\n=== MÉTODOS ESPECÍFICOS DE CADA TIPO ===");
        
        // Testando métodos específicos com casting
        for (Usuario usuario : todosUsuarios) {
            System.out.println("\n--- " + usuario.getNome() + " ---");
            
            if (usuario instanceof Estudante) {
                Estudante estudanteCast = (Estudante) usuario;
                estudanteCast.estudar();
                System.out.println("É graduação? " + estudanteCast.isGraduacao());
                
            } else if (usuario instanceof Professor) {
                Professor professorCast = (Professor) usuario;
                professorCast.lecionar();
                System.out.println("É professor titular? " + professorCast.isTitular());
                System.out.println("Limite especial: " + professorCast.getLimiteEspecial() + " livros");
                
            } else if (usuario instanceof Funcionario) {
                Funcionario funcionarioCast = (Funcionario) usuario;
                funcionarioCast.trabalhar();
                funcionarioCast.atenderUsuario();
                System.out.println("É bibliotecário? " + funcionarioCast.isBibliotecario());
                System.out.println("É coordenador ou superior? " + funcionarioCast.isCoordenadorOuSuperior());
                System.out.println("Salário com bônus: R$ " + String.format("%.2f", funcionarioCast.calcularSalarioComBonus()));
                System.out.println("Informações funcionais: " + funcionarioCast.obterInformacoesFuncionais());
                
            } else if (usuario instanceof UsuarioExterno) {
                UsuarioExterno externoCast = (UsuarioExterno) usuario;
                externoCast.pesquisar();
                externoCast.solicitarAcessoEspecial();
                System.out.println("É pesquisador? " + externoCast.isPesquisador());
                System.out.println("É estudante externo? " + externoCast.isEstudanteExterno());
                System.out.println("É professor visitante? " + externoCast.isProfessorVisitante());
                System.out.println("Informações externas: " + externoCast.obterInformacoesExternas());
            }
        }

        System.out.println("\n=== COMPARAÇÃO DE LIMITES ===");
        System.out.println("Comparando limites de empréstimo:");
        
        for (int i = 0; i < todosUsuarios.length; i++) {
            for (int j = i + 1; j < todosUsuarios.length; j++) {
                Usuario usuario1 = todosUsuarios[i];
                Usuario usuario2 = todosUsuarios[j];
                
                int limite1 = usuario1.getLimiteEmprestimos();
                int limite2 = usuario2.getLimiteEmprestimos();
                
                String comparacao;
                if (limite1 > limite2) {
                    comparacao = "maior que";
                } else if (limite1 < limite2) {
                    comparacao = "menor que";
                } else {
                    comparacao = "igual a";
                }
                
                System.out.println(usuario1.getNome() + " (" + limite1 + ") tem limite " + 
                                 comparacao + " " + usuario2.getNome() + " (" + limite2 + ")");
            }
        }

        System.out.println("\n=== TESTE DE VALIDAÇÕES ===");
        try {
            // Teste de validação - cargo vazio
            new Funcionario("Teste", "teste@email.com", "T001", "", "TI", 2000.0, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado (Funcionário): " + e.getMessage());
        }

        try {
            // Teste de validação - instituição nula
            new UsuarioExterno("Teste", "teste@email.com", "T002", null, "Pesquisador", "IA", false);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado (Usuário Externo): " + e.getMessage());
        }

        System.out.println("\n=== ESTATÍSTICAS GERAIS ===");
        int totalUsuarios = todosUsuarios.length;
        int totalLimite = 0;
        int maxLimite = 0;
        int minLimite = Integer.MAX_VALUE;
        String usuarioMaxLimite = "";
        String usuarioMinLimite = "";

        for (Usuario usuario : todosUsuarios) {
            int limite = usuario.getLimiteEmprestimos();
            totalLimite += limite;
            
            if (limite > maxLimite) {
                maxLimite = limite;
                usuarioMaxLimite = usuario.getNome();
            }
            
            if (limite < minLimite) {
                minLimite = limite;
                usuarioMinLimite = usuario.getNome();
            }
        }

        System.out.println("Total de usuários: " + totalUsuarios);
        System.out.println("Limite médio: " + (totalLimite / totalUsuarios) + " livros");
        System.out.println("Maior limite: " + maxLimite + " livros (" + usuarioMaxLimite + ")");
        System.out.println("Menor limite: " + minLimite + " livros (" + usuarioMinLimite + ")");
        System.out.println("Total de livros que podem ser emprestados: " + totalLimite);

        System.out.println("\n=== DEMONSTRAÇÃO CONCLUÍDA ===");
        System.out.println("Polimorfismo funcionando perfeitamente com todos os tipos de usuários!");
        System.out.println("\nConceitos demonstrados:");
        System.out.println("- Herança: Todas as classes herdam de Usuario");
        System.out.println("- Polimorfismo: getLimiteEmprestimos() implementado diferentemente");
        System.out.println("- Encapsulamento: Atributos privados com validação");
        System.out.println("- Abstração: Métodos abstratos na classe base");
        System.out.println("- Casting: Conversão para tipos específicos quando necessário");
    }
}
