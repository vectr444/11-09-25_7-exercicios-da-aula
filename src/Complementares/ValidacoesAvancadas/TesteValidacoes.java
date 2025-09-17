package Complementares.ValidacoesAvancadas;

import java.time.LocalDate;

public class TesteValidacoes {
    public static void main(String[] args) {
        System.out.println("=== TESTE DE VALIDAÇÕES AVANÇADAS ===\n");

        // Teste 1: Validação de ISBN
        System.out.println("=== TESTE 1: VALIDAÇÃO DE ISBN ===");
        testarISBN();
        
        // Teste 2: Validação de Email
        System.out.println("\n=== TESTE 2: VALIDAÇÃO DE EMAIL ===");
        testarEmail();
        
        // Teste 3: Validação de Idade
        System.out.println("\n=== TESTE 3: VALIDAÇÃO DE IDADE ===");
        testarIdade();
        
        // Teste 4: Validação Completa de Usuário
        System.out.println("\n=== TESTE 4: VALIDAÇÃO COMPLETA DE USUÁRIO ===");
        testarValidacaoCompleta();
        
        // Teste 5: Validação de Livro
        System.out.println("\n=== TESTE 5: VALIDAÇÃO DE LIVRO ===");
        testarValidacaoLivro();
        
        System.out.println("\n=== TESTES CONCLUÍDOS ===");
    }

    private static void testarISBN() {
        String[] isbns = {
            "978-0132350884",  // ISBN-13 válido
            "0132350882",      // ISBN-10 válido
            "9780132350884",   // ISBN-13 sem hífens
            "013235088X",      // ISBN-10 com X
            "1234567890",      // ISBN-10 inválido
            "978-0132350885",  // ISBN-13 inválido
            "abc123",          // Formato inválido
            ""                 // Vazio
        };

        for (String isbn : isbns) {
            System.out.println("ISBN: " + isbn);
            System.out.println("Válido: " + ISBNValidator.isValidISBN(isbn));
            System.out.println("Tipo: " + ISBNValidator.getISBNType(isbn));
            System.out.println("Formatado: " + ISBNValidator.formatISBN(isbn));
            System.out.println("---");
        }

        // Teste de conversão
        System.out.println("Conversão ISBN-10 para ISBN-13:");
        String isbn10 = "0132350882";
        if (ISBNValidator.isValidISBN10(ISBNValidator.cleanISBN(isbn10))) {
            String isbn13 = ISBNValidator.convertToISBN13(isbn10);
            System.out.println(isbn10 + " -> " + isbn13);
        }
    }

    private static void testarEmail() {
        String[] emails = {
            "usuario@gmail.com",
            "teste@empresa.com.br",
            "user.name@domain.co.uk",
            "user+tag@example.org",
            "invalid-email",
            "@domain.com",
            "user@",
            "user@domain",
            "user@tempmail.org",  // Email temporário
            "user@10minutemail.com", // Email temporário
            ""  // Vazio
        };

        for (String email : emails) {
            System.out.println("Email: " + email);
            System.out.println("Válido: " + EmailValidator.isValidEmail(email));
            System.out.println("Válido (rigoroso): " + EmailValidator.isValidEmailStrict(email));
            System.out.println("Temporário: " + EmailValidator.isTemporaryEmail(email));
            System.out.println("Corporativo: " + EmailValidator.isCorporateEmail(email));
            System.out.println("Profissional: " + EmailValidator.isProfessionalEmail(email));
            System.out.println("Mascarado: " + EmailValidator.maskEmail(email));
            System.out.println("---");
        }

        // Teste de validação com resultado detalhado
        System.out.println("Validação detalhada:");
        EmailValidator.ValidationResult result = EmailValidator.validateEmail("usuario@gmail.com", true, false);
        System.out.println(result);
    }

    private static void testarIdade() {
        String[] datas = {
            "15/03/1990",  // 34 anos
            "01/01/2010",  // 14 anos (menor de idade)
            "25/12/2000",  // 23 anos
            "10/06/1950",  // 73 anos
            "31/12/2025",  // Data futura
            "32/13/1990",  // Data inválida
            "abc/def/ghi", // Formato inválido
            ""             // Vazio
        };

        for (String data : datas) {
            System.out.println("Data: " + data);
            try {
                int idade = IdadeValidator.calcularIdade(data);
                System.out.println("Idade: " + idade + " anos");
                System.out.println("Válida: " + IdadeValidator.isValidAge(idade));
                System.out.println("Maior de idade: " + IdadeValidator.isMaiorDeIdade(idade));
                System.out.println("Categoria: " + IdadeValidator.getCategoriaIdade(idade));
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
            System.out.println("---");
        }

        // Teste com LocalDate
        System.out.println("Teste com LocalDate:");
        LocalDate dataNascimento = LocalDate.of(1990, 3, 15);
        System.out.println("Data: " + dataNascimento);
        System.out.println("Idade: " + IdadeValidator.calcularIdade(dataNascimento));
        System.out.println("É aniversário hoje: " + IdadeValidator.isAniversarioHoje(dataNascimento));
        System.out.println("Dias para aniversário: " + IdadeValidator.diasParaAniversario(dataNascimento));
    }

    private static void testarValidacaoCompleta() {
        System.out.println("=== CASOS DE TESTE PARA VALIDAÇÃO COMPLETA ===");

        // Caso 1: Dados válidos
        System.out.println("CASO 1: Dados válidos");
        ValidationManager.ValidationResult result1 = ValidationManager.validateUserData(
            "João Silva Santos",
            "joao.silva@gmail.com",
            "15/03/1990",
            "978-0132350884"
        );
        System.out.println(result1);

        // Caso 2: Nome inválido
        System.out.println("CASO 2: Nome inválido");
        ValidationManager.ValidationResult result2 = ValidationManager.validateUserData(
            "J",  // Nome muito curto
            "joao@gmail.com",
            "15/03/1990",
            null
        );
        System.out.println(result2);

        // Caso 3: Email inválido
        System.out.println("CASO 3: Email inválido");
        ValidationManager.ValidationResult result3 = ValidationManager.validateUserData(
            "Maria Santos",
            "email-invalido",  // Email inválido
            "20/05/1985",
            null
        );
        System.out.println(result3);

        // Caso 4: Idade inválida
        System.out.println("CASO 4: Idade inválida");
        ValidationManager.ValidationResult result4 = ValidationManager.validateUserData(
            "Ana Costa",
            "ana@email.com",
            "01/01/2010",  // Menor de 16 anos
            null
        );
        System.out.println(result4);

        // Caso 5: ISBN inválido
        System.out.println("CASO 5: ISBN inválido");
        ValidationManager.ValidationResult result5 = ValidationManager.validateUserData(
            "Carlos Oliveira",
            "carlos@email.com",
            "10/08/1980",
            "123456789"  // ISBN inválido
        );
        System.out.println(result5);

        // Caso 6: Múltiplos erros
        System.out.println("CASO 6: Múltiplos erros");
        ValidationManager.ValidationResult result6 = ValidationManager.validateUserData(
            "",  // Nome vazio
            "email",  // Email inválido
            "32/13/1990",  // Data inválida
            "abc"  // ISBN inválido
        );
        System.out.println(result6);
    }

    private static void testarValidacaoLivro() {
        System.out.println("=== CASOS DE TESTE PARA VALIDAÇÃO DE LIVRO ===");

        // Caso 1: Livro válido
        System.out.println("CASO 1: Livro válido");
        ValidationManager.ValidationResult result1 = ValidationManager.validateBookData(
            "Clean Code",
            "Robert C. Martin",
            "978-0132350884",
            2008
        );
        System.out.println(result1);

        // Caso 2: Título inválido
        System.out.println("CASO 2: Título inválido");
        ValidationManager.ValidationResult result2 = ValidationManager.validateBookData(
            "",  // Título vazio
            "Autor",
            "978-0132350884",
            2008
        );
        System.out.println(result2);

        // Caso 3: Autor inválido
        System.out.println("CASO 3: Autor inválido");
        ValidationManager.ValidationResult result3 = ValidationManager.validateBookData(
            "Título",
            "A",  // Autor muito curto
            "978-0132350884",
            2008
        );
        System.out.println(result3);

        // Caso 4: Ano inválido
        System.out.println("CASO 4: Ano inválido");
        ValidationManager.ValidationResult result4 = ValidationManager.validateBookData(
            "Título",
            "Autor",
            "978-0132350884",
            2030  // Ano futuro
        );
        System.out.println(result4);

        // Caso 5: Múltiplos erros
        System.out.println("CASO 5: Múltiplos erros");
        ValidationManager.ValidationResult result5 = ValidationManager.validateBookData(
            "",  // Título vazio
            "",  // Autor vazio
            "123",  // ISBN inválido
            -100  // Ano inválido
        );
        System.out.println(result5);
    }
}
