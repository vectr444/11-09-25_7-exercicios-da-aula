package Complementares.ValidacoesAvancadas;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ValidationManager {
    
    // Configurações padrão
    private static final int IDADE_MINIMA_PADRAO = 16;
    private static final int IDADE_MAXIMA_PADRAO = 120;
    private static final boolean VALIDACAO_EMAIL_RIGOROSA = true;
    private static final boolean PERMITIR_EMAIL_TEMPORARIO = false;

    /**
     * Valida todos os dados de um usuário
     * @param nome Nome do usuário
     * @param email Email do usuário
     * @param dataNascimento Data de nascimento
     * @param isbn ISBN (opcional, para livros)
     * @return Resultado da validação completa
     */
    public static ValidationResult validateUserData(String nome, String email, String dataNascimento, String isbn) {
        ValidationResult result = new ValidationResult();
        
        // Validação do nome
        ValidationResult nomeResult = validateNome(nome);
        if (!nomeResult.isValid()) {
            result.addErrors(nomeResult.getErrors());
        } else {
            result.addInfos(nomeResult.getInfos());
        }
        
        // Validação do email
        EmailValidator.ValidationResult emailResult = EmailValidator.validateEmail(email, VALIDACAO_EMAIL_RIGOROSA, PERMITIR_EMAIL_TEMPORARIO);
        if (!emailResult.isValid()) {
            result.addErrors(emailResult.getErrors());
        } else {
            result.addInfos(emailResult.getInfos());
        }
        
        // Validação da idade
        ValidationResult idadeResult = validateIdade(dataNascimento);
        if (!idadeResult.isValid()) {
            result.addErrors(idadeResult.getErrors());
        } else {
            result.addInfos(idadeResult.getInfos());
        }
        
        // Validação do ISBN (se fornecido)
        if (isbn != null && !isbn.trim().isEmpty()) {
            ValidationResult isbnResult = validateISBN(isbn);
            if (!isbnResult.isValid()) {
                result.addErrors(isbnResult.getErrors());
            } else {
                result.addInfos(isbnResult.getInfos());
            }
        }
        
        // Define se a validação geral é válida
        result.setValid(result.getErrors().isEmpty());
        
        return result;
    }

    /**
     * Valida nome do usuário
     * @param nome Nome a ser validado
     * @return Resultado da validação
     */
    public static ValidationResult validateNome(String nome) {
        ValidationResult result = new ValidationResult();
        
        if (nome == null || nome.trim().isEmpty()) {
            result.addError("Nome não pode ser nulo ou vazio");
            return result;
        }
        
        String nomeLimpo = nome.trim();
        
        // Verifica tamanho mínimo
        if (nomeLimpo.length() < 2) {
            result.addError("Nome deve ter pelo menos 2 caracteres");
            return result;
        }
        
        // Verifica tamanho máximo
        if (nomeLimpo.length() > 100) {
            result.addError("Nome deve ter no máximo 100 caracteres");
            return result;
        }
        
        // Verifica se contém apenas letras, espaços e alguns caracteres especiais
        if (!nomeLimpo.matches("^[a-zA-ZÀ-ÿ\\s'-]+$")) {
            result.addError("Nome deve conter apenas letras, espaços, hífens e apostrofes");
            return result;
        }
        
        // Verifica se não começa ou termina com espaço
        if (nomeLimpo.startsWith(" ") || nomeLimpo.endsWith(" ")) {
            result.addError("Nome não pode começar ou terminar com espaço");
            return result;
        }
        
        // Verifica se não tem espaços múltiplos
        if (nomeLimpo.contains("  ")) {
            result.addError("Nome não pode conter espaços múltiplos");
            return result;
        }
        
        result.setValid(true);
        result.addInfo("Nome válido: " + nomeLimpo);
        
        // Informações adicionais
        String[] partes = nomeLimpo.split("\\s+");
        result.addInfo("Número de palavras: " + partes.length);
        
        if (partes.length >= 2) {
            result.addInfo("Primeiro nome: " + partes[0]);
            result.addInfo("Último nome: " + partes[partes.length - 1]);
        }
        
        return result;
    }

    /**
     * Valida idade a partir da data de nascimento
     * @param dataNascimento Data de nascimento
     * @return Resultado da validação
     */
    public static ValidationResult validateIdade(String dataNascimento) {
        ValidationResult result = new ValidationResult();
        
        if (dataNascimento == null || dataNascimento.trim().isEmpty()) {
            result.addError("Data de nascimento não pode ser nula ou vazia");
            return result;
        }
        
        try {
            LocalDate data = IdadeValidator.parseData(dataNascimento);
            int idade = IdadeValidator.calcularIdade(data);
            
            IdadeValidator.ValidationResult idadeResult = IdadeValidator.validateAge(idade, IDADE_MINIMA_PADRAO, IDADE_MAXIMA_PADRAO);
            
            if (!idadeResult.isValid()) {
                result.addErrors(idadeResult.getErrors());
            } else {
                result.addInfos(idadeResult.getInfos());
                result.setValid(true);
            }
            
        } catch (Exception e) {
            result.addError("Data de nascimento inválida: " + e.getMessage());
        }
        
        return result;
    }

    /**
     * Valida ISBN
     * @param isbn ISBN a ser validado
     * @return Resultado da validação
     */
    public static ValidationResult validateISBN(String isbn) {
        ValidationResult result = new ValidationResult();
        
        if (isbn == null || isbn.trim().isEmpty()) {
            result.addError("ISBN não pode ser nulo ou vazio");
            return result;
        }
        
        String isbnLimpo = ISBNValidator.cleanISBN(isbn);
        
        if (!ISBNValidator.isValidISBN(isbn)) {
            result.addError("ISBN inválido: " + isbn);
            return result;
        }
        
        result.setValid(true);
        result.addInfo("ISBN válido: " + ISBNValidator.formatISBN(isbn));
        result.addInfo("Tipo: " + ISBNValidator.getISBNType(isbn));
        
        return result;
    }

    /**
     * Valida dados de um livro
     * @param titulo Título do livro
     * @param autor Autor do livro
     * @param isbn ISBN do livro
     * @param anoPublicacao Ano de publicação
     * @return Resultado da validação
     */
    public static ValidationResult validateBookData(String titulo, String autor, String isbn, int anoPublicacao) {
        ValidationResult result = new ValidationResult();
        
        // Validação do título
        if (titulo == null || titulo.trim().isEmpty()) {
            result.addError("Título não pode ser nulo ou vazio");
        } else if (titulo.trim().length() < 1) {
            result.addError("Título deve ter pelo menos 1 caractere");
        } else if (titulo.trim().length() > 200) {
            result.addError("Título deve ter no máximo 200 caracteres");
        } else {
            result.addInfo("Título válido: " + titulo.trim());
        }
        
        // Validação do autor
        if (autor == null || autor.trim().isEmpty()) {
            result.addError("Autor não pode ser nulo ou vazio");
        } else if (autor.trim().length() < 2) {
            result.addError("Autor deve ter pelo menos 2 caracteres");
        } else if (autor.trim().length() > 100) {
            result.addError("Autor deve ter no máximo 100 caracteres");
        } else {
            result.addInfo("Autor válido: " + autor.trim());
        }
        
        // Validação do ISBN
        ValidationResult isbnResult = validateISBN(isbn);
        if (!isbnResult.isValid()) {
            result.addErrors(isbnResult.getErrors());
        } else {
            result.addInfos(isbnResult.getInfos());
        }
        
        // Validação do ano de publicação
        int anoAtual = LocalDate.now().getYear();
        if (anoPublicacao < 1000) {
            result.addError("Ano de publicação deve ser maior que 1000");
        } else if (anoPublicacao > anoAtual) {
            result.addError("Ano de publicação não pode ser no futuro");
        } else {
            result.addInfo("Ano de publicação válido: " + anoPublicacao);
        }
        
        result.setValid(result.getErrors().isEmpty());
        return result;
    }

    /**
     * Classe para resultado de validação
     */
    public static class ValidationResult {
        private boolean valid = false;
        private List<String> errors = new ArrayList<>();
        private List<String> infos = new ArrayList<>();
        
        public boolean isValid() { return valid; }
        public void setValid(boolean valid) { this.valid = valid; }
        
        public void addError(String error) { errors.add(error); }
        public void addInfo(String info) { infos.add(info); }
        
        public void addErrors(List<String> errors) { this.errors.addAll(errors); }
        public void addInfos(List<String> infos) { this.infos.addAll(infos); }
        
        public List<String> getErrors() { return new ArrayList<>(errors); }
        public List<String> getInfos() { return new ArrayList<>(infos); }
        
        public boolean hasErrors() { return !errors.isEmpty(); }
        public boolean hasInfos() { return !infos.isEmpty(); }
        
        public int getErrorCount() { return errors.size(); }
        public int getInfoCount() { return infos.size(); }
        
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("=== RESULTADO DA VALIDAÇÃO ===\n");
            sb.append("Válido: ").append(valid ? "Sim" : "Não").append("\n");
            sb.append("Erros: ").append(getErrorCount()).append("\n");
            sb.append("Informações: ").append(getInfoCount()).append("\n\n");
            
            if (!errors.isEmpty()) {
                sb.append("ERROS:\n");
                for (int i = 0; i < errors.size(); i++) {
                    sb.append((i + 1)).append(". ").append(errors.get(i)).append("\n");
                }
                sb.append("\n");
            }
            
            if (!infos.isEmpty()) {
                sb.append("INFORMAÇÕES:\n");
                for (int i = 0; i < infos.size(); i++) {
                    sb.append((i + 1)).append(". ").append(infos.get(i)).append("\n");
                }
            }
            
            return sb.toString();
        }
    }
}
