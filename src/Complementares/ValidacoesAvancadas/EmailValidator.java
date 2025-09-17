package Complementares.ValidacoesAvancadas;

import java.util.regex.Pattern;
import java.util.Arrays;
import java.util.List;

public class EmailValidator {
    
    // Padrão regex para validação básica de email
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"
    );
    
    // Padrão mais rigoroso para validação avançada
    private static final Pattern STRICT_EMAIL_PATTERN = Pattern.compile(
        "^[a-zA-Z0-9]([a-zA-Z0-9._-]*[a-zA-Z0-9])?@[a-zA-Z0-9]([a-zA-Z0-9.-]*[a-zA-Z0-9])?\\.[a-zA-Z]{2,}$"
    );
    
    // Lista de domínios de email temporários/descartáveis
    private static final List<String> TEMPORARY_EMAIL_DOMAINS = Arrays.asList(
        "10minutemail.com", "tempmail.org", "guerrillamail.com", "mailinator.com",
        "yopmail.com", "temp-mail.org", "throwaway.email", "getnada.com"
    );
    
    // Lista de domínios de email corporativos comuns
    private static final List<String> CORPORATE_EMAIL_DOMAINS = Arrays.asList(
        "gmail.com", "yahoo.com", "hotmail.com", "outlook.com", "live.com",
        "icloud.com", "aol.com", "protonmail.com"
    );

    /**
     * Valida se um email é válido (validação básica)
     * @param email O email a ser validado
     * @return true se o email for válido, false caso contrário
     */
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        
        String cleanEmail = email.trim().toLowerCase();
        return EMAIL_PATTERN.matcher(cleanEmail).matches();
    }

    /**
     * Valida se um email é válido (validação rigorosa)
     * @param email O email a ser validado
     * @return true se o email for válido, false caso contrário
     */
    public static boolean isValidEmailStrict(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        
        String cleanEmail = email.trim().toLowerCase();
        
        // Verifica padrão rigoroso
        if (!STRICT_EMAIL_PATTERN.matcher(cleanEmail).matches()) {
            return false;
        }
        
        // Verifica se não começa ou termina com ponto
        if (cleanEmail.startsWith(".") || cleanEmail.endsWith(".")) {
            return false;
        }
        
        // Verifica se não tem pontos consecutivos
        if (cleanEmail.contains("..")) {
            return false;
        }
        
        return true;
    }

    /**
     * Verifica se o email é de um domínio temporário/descartável
     * @param email O email a ser verificado
     * @return true se for email temporário, false caso contrário
     */
    public static boolean isTemporaryEmail(String email) {
        if (!isValidEmail(email)) {
            return false;
        }
        
        String domain = getDomain(email);
        return TEMPORARY_EMAIL_DOMAINS.contains(domain.toLowerCase());
    }

    /**
     * Verifica se o email é de um domínio corporativo comum
     * @param email O email a ser verificado
     * @return true se for email corporativo, false caso contrário
     */
    public static boolean isCorporateEmail(String email) {
        if (!isValidEmail(email)) {
            return false;
        }
        
        String domain = getDomain(email);
        return CORPORATE_EMAIL_DOMAINS.contains(domain.toLowerCase());
    }

    /**
     * Extrai o domínio do email
     * @param email O email
     * @return O domínio do email
     */
    public static String getDomain(String email) {
        if (!isValidEmail(email)) {
            return "";
        }
        
        int atIndex = email.lastIndexOf('@');
        if (atIndex == -1) {
            return "";
        }
        
        return email.substring(atIndex + 1).toLowerCase();
    }

    /**
     * Extrai o nome de usuário do email
     * @param email O email
     * @return O nome de usuário
     */
    public static String getUsername(String email) {
        if (!isValidEmail(email)) {
            return "";
        }
        
        int atIndex = email.lastIndexOf('@');
        if (atIndex == -1) {
            return "";
        }
        
        return email.substring(0, atIndex).toLowerCase();
    }

    /**
     * Verifica se o email tem um formato apropriado para uso profissional
     * @param email O email a ser verificado
     * @return true se for apropriado para uso profissional
     */
    public static boolean isProfessionalEmail(String email) {
        if (!isValidEmailStrict(email)) {
            return false;
        }
        
        // Não pode ser email temporário
        if (isTemporaryEmail(email)) {
            return false;
        }
        
        String username = getUsername(email);
        
        // Verifica se o nome de usuário não contém caracteres inadequados
        if (username.contains("+") || username.contains("_")) {
            return false;
        }
        
        // Verifica se não é muito curto ou muito longo
        if (username.length() < 3 || username.length() > 30) {
            return false;
        }
        
        return true;
    }

    /**
     * Mascara o email para exibição (ex: j***@gmail.com)
     * @param email O email a ser mascarado
     * @return Email mascarado
     */
    public static String maskEmail(String email) {
        if (!isValidEmail(email)) {
            return email;
        }
        
        String username = getUsername(email);
        String domain = getDomain(email);
        
        if (username.length() <= 2) {
            return username.charAt(0) + "***@" + domain;
        }
        
        String maskedUsername = username.charAt(0) + "***" + username.charAt(username.length() - 1);
        return maskedUsername + "@" + domain;
    }

    /**
     * Normaliza o email (remove espaços, converte para minúsculas)
     * @param email O email a ser normalizado
     * @return Email normalizado
     */
    public static String normalizeEmail(String email) {
        if (email == null) {
            return "";
        }
        
        return email.trim().toLowerCase();
    }

    /**
     * Valida email com diferentes níveis de rigor
     * @param email O email a ser validado
     * @param strict Se deve usar validação rigorosa
     * @param allowTemporary Se permite emails temporários
     * @return Resultado da validação
     */
    public static ValidationResult validateEmail(String email, boolean strict, boolean allowTemporary) {
        ValidationResult result = new ValidationResult();
        
        if (email == null || email.trim().isEmpty()) {
            result.addError("Email não pode ser nulo ou vazio");
            return result;
        }
        
        String normalizedEmail = normalizeEmail(email);
        
        // Validação básica
        if (!isValidEmail(normalizedEmail)) {
            result.addError("Formato de email inválido");
            return result;
        }
        
        // Validação rigorosa
        if (strict && !isValidEmailStrict(normalizedEmail)) {
            result.addError("Email não atende aos critérios rigorosos");
            return result;
        }
        
        // Verificação de email temporário
        if (!allowTemporary && isTemporaryEmail(normalizedEmail)) {
            result.addError("Emails temporários não são permitidos");
            return result;
        }
        
        result.setValid(true);
        result.addInfo("Email válido");
        
        // Informações adicionais
        if (isCorporateEmail(normalizedEmail)) {
            result.addInfo("Email corporativo detectado");
        }
        
        if (isProfessionalEmail(normalizedEmail)) {
            result.addInfo("Email apropriado para uso profissional");
        }
        
        return result;
    }

    /**
     * Classe para resultado de validação
     */
    public static class ValidationResult {
        private boolean valid = false;
        private java.util.List<String> errors = new java.util.ArrayList<>();
        private java.util.List<String> infos = new java.util.ArrayList<>();
        
        public boolean isValid() { return valid; }
        public void setValid(boolean valid) { this.valid = valid; }
        
        public void addError(String error) { errors.add(error); }
        public void addInfo(String info) { infos.add(info); }
        
        public java.util.List<String> getErrors() { return new java.util.ArrayList<>(errors); }
        public java.util.List<String> getInfos() { return new java.util.ArrayList<>(infos); }
        
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("Válido: ").append(valid ? "Sim" : "Não").append("\n");
            
            if (!errors.isEmpty()) {
                sb.append("Erros:\n");
                for (String error : errors) {
                    sb.append("- ").append(error).append("\n");
                }
            }
            
            if (!infos.isEmpty()) {
                sb.append("Informações:\n");
                for (String info : infos) {
                    sb.append("- ").append(info).append("\n");
                }
            }
            
            return sb.toString();
        }
    }
}
