package Complementares.ValidacoesAvancadas;

import java.util.regex.Pattern;

public class ISBNValidator {
    
    // Padrões regex para diferentes formatos de ISBN
    private static final Pattern ISBN_10_PATTERN = Pattern.compile("^\\d{9}[\\dX]$");
    private static final Pattern ISBN_13_PATTERN = Pattern.compile("^\\d{13}$");
    private static final Pattern ISBN_CLEAN_PATTERN = Pattern.compile("[^\\dX]");

    /**
     * Valida se um ISBN é válido (ISBN-10 ou ISBN-13)
     * @param isbn O ISBN a ser validado
     * @return true se o ISBN for válido, false caso contrário
     */
    public static boolean isValidISBN(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            return false;
        }
        
        String cleanISBN = cleanISBN(isbn);
        
        // Verifica se é ISBN-10 ou ISBN-13
        if (cleanISBN.length() == 10) {
            return isValidISBN10(cleanISBN);
        } else if (cleanISBN.length() == 13) {
            return isValidISBN13(cleanISBN);
        }
        
        return false;
    }

    /**
     * Valida ISBN-10
     * @param isbn ISBN-10 limpo (apenas dígitos e X)
     * @return true se válido
     */
    public static boolean isValidISBN10(String isbn) {
        if (!ISBN_10_PATTERN.matcher(isbn).matches()) {
            return false;
        }
        
        int sum = 0;
        for (int i = 0; i < 9; i++) {
            int digit = Character.getNumericValue(isbn.charAt(i));
            sum += digit * (10 - i);
        }
        
        char checkChar = isbn.charAt(9);
        int checkDigit;
        if (checkChar == 'X') {
            checkDigit = 10;
        } else {
            checkDigit = Character.getNumericValue(checkChar);
        }
        
        return (sum + checkDigit) % 11 == 0;
    }

    /**
     * Valida ISBN-13
     * @param isbn ISBN-13 limpo (apenas dígitos)
     * @return true se válido
     */
    public static boolean isValidISBN13(String isbn) {
        if (!ISBN_13_PATTERN.matcher(isbn).matches()) {
            return false;
        }
        
        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = Character.getNumericValue(isbn.charAt(i));
            sum += digit * (i % 2 == 0 ? 1 : 3);
        }
        
        int checkDigit = Character.getNumericValue(isbn.charAt(12));
        return (10 - (sum % 10)) % 10 == checkDigit;
    }

    /**
     * Limpa o ISBN removendo hífens, espaços e outros caracteres
     * @param isbn ISBN original
     * @return ISBN limpo
     */
    public static String cleanISBN(String isbn) {
        if (isbn == null) {
            return "";
        }
        return ISBN_CLEAN_PATTERN.matcher(isbn.toUpperCase()).replaceAll("");
    }

    /**
     * Formata ISBN para exibição
     * @param isbn ISBN limpo
     * @return ISBN formatado
     */
    public static String formatISBN(String isbn) {
        String clean = cleanISBN(isbn);
        
        if (clean.length() == 10) {
            return String.format("%s-%s-%s-%s", 
                clean.substring(0, 1),
                clean.substring(1, 4),
                clean.substring(4, 9),
                clean.substring(9));
        } else if (clean.length() == 13) {
            return String.format("%s-%s-%s-%s-%s",
                clean.substring(0, 3),
                clean.substring(3, 4),
                clean.substring(4, 7),
                clean.substring(7, 12),
                clean.substring(12));
        }
        
        return clean;
    }

    /**
     * Detecta o tipo de ISBN
     * @param isbn ISBN a ser analisado
     * @return "ISBN-10", "ISBN-13" ou "INVÁLIDO"
     */
    public static String getISBNType(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            return "INVÁLIDO";
        }
        
        String clean = cleanISBN(isbn);
        
        if (clean.length() == 10) {
            return isValidISBN10(clean) ? "ISBN-10" : "INVÁLIDO";
        } else if (clean.length() == 13) {
            return isValidISBN13(clean) ? "ISBN-13" : "INVÁLIDO";
        }
        
        return "INVÁLIDO";
    }

    /**
     * Converte ISBN-10 para ISBN-13
     * @param isbn10 ISBN-10 válido
     * @return ISBN-13 correspondente
     */
    public static String convertToISBN13(String isbn10) {
        if (!isValidISBN10(isbn10)) {
            throw new IllegalArgumentException("ISBN-10 inválido para conversão");
        }
        
        String clean = cleanISBN(isbn10);
        String isbn13 = "978" + clean.substring(0, 9);
        
        // Calcula dígito verificador
        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = Character.getNumericValue(isbn13.charAt(i));
            sum += digit * (i % 2 == 0 ? 1 : 3);
        }
        
        int checkDigit = (10 - (sum % 10)) % 10;
        return isbn13 + checkDigit;
    }

    /**
     * Gera um ISBN-13 válido para testes
     * @return ISBN-13 válido
     */
    public static String generateValidISBN13() {
        String prefix = "978";
        String random = String.format("%09d", (int)(Math.random() * 1000000000));
        String isbn13 = prefix + random;
        
        // Calcula dígito verificador
        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = Character.getNumericValue(isbn13.charAt(i));
            sum += digit * (i % 2 == 0 ? 1 : 3);
        }
        
        int checkDigit = (10 - (sum % 10)) % 10;
        return isbn13 + checkDigit;
    }

    /**
     * Valida e retorna informações detalhadas sobre o ISBN
     * @param isbn ISBN a ser analisado
     * @return String com informações detalhadas
     */
    public static String getISBNInfo(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            return "ISBN nulo ou vazio";
        }
        
        String clean = cleanISBN(isbn);
        String type = getISBNType(isbn);
        String formatted = formatISBN(isbn);
        
        StringBuilder info = new StringBuilder();
        info.append("ISBN Original: ").append(isbn).append("\n");
        info.append("ISBN Limpo: ").append(clean).append("\n");
        info.append("ISBN Formatado: ").append(formatted).append("\n");
        info.append("Tipo: ").append(type).append("\n");
        info.append("Válido: ").append(isValidISBN(isbn) ? "Sim" : "Não");
        
        if (type.equals("ISBN-10") && isValidISBN10(clean)) {
            info.append("\nConversão para ISBN-13: ").append(convertToISBN13(clean));
        }
        
        return info.toString();
    }
}
