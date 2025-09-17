package Complementares.ValidacoesAvancadas;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class IdadeValidator {
    
    // Idade mínima padrão para cadastro
    private static final int IDADE_MINIMA_PADRAO = 16;
    
    // Idade máxima para cadastro (opcional)
    private static final int IDADE_MAXIMA_PADRAO = 120;
    
    // Formatos de data aceitos
    private static final DateTimeFormatter[] DATE_FORMATTERS = {
        DateTimeFormatter.ofPattern("dd/MM/yyyy"),
        DateTimeFormatter.ofPattern("dd-MM-yyyy"),
        DateTimeFormatter.ofPattern("yyyy-MM-dd"),
        DateTimeFormatter.ofPattern("dd/MM/yy"),
        DateTimeFormatter.ofPattern("dd-MM-yy")
    };

    /**
     * Valida se uma idade é válida para cadastro
     * @param idade A idade em anos
     * @return true se a idade for válida, false caso contrário
     */
    public static boolean isValidAge(int idade) {
        return isValidAge(idade, IDADE_MINIMA_PADRAO, IDADE_MAXIMA_PADRAO);
    }

    /**
     * Valida se uma idade é válida para cadastro com limites customizados
     * @param idade A idade em anos
     * @param idadeMinima Idade mínima permitida
     * @param idadeMaxima Idade máxima permitida
     * @return true se a idade for válida, false caso contrário
     */
    public static boolean isValidAge(int idade, int idadeMinima, int idadeMaxima) {
        return idade >= idadeMinima && idade <= idadeMaxima;
    }

    /**
     * Calcula a idade a partir de uma data de nascimento
     * @param dataNascimento A data de nascimento
     * @return A idade em anos
     */
    public static int calcularIdade(LocalDate dataNascimento) {
        if (dataNascimento == null) {
            throw new IllegalArgumentException("Data de nascimento não pode ser nula");
        }
        
        if (dataNascimento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Data de nascimento não pode ser no futuro");
        }
        
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }

    /**
     * Calcula a idade a partir de uma string de data
     * @param dataNascimentoString A data de nascimento como string
     * @return A idade em anos
     */
    public static int calcularIdade(String dataNascimentoString) {
        LocalDate dataNascimento = parseData(dataNascimentoString);
        return calcularIdade(dataNascimento);
    }

    /**
     * Valida se uma data de nascimento é válida para cadastro
     * @param dataNascimento A data de nascimento
     * @return true se a data for válida, false caso contrário
     */
    public static boolean isValidBirthDate(LocalDate dataNascimento) {
        if (dataNascimento == null) {
            return false;
        }
        
        if (dataNascimento.isAfter(LocalDate.now())) {
            return false;
        }
        
        int idade = calcularIdade(dataNascimento);
        return isValidAge(idade);
    }

    /**
     * Valida se uma data de nascimento é válida para cadastro com limites customizados
     * @param dataNascimento A data de nascimento
     * @param idadeMinima Idade mínima permitida
     * @param idadeMaxima Idade máxima permitida
     * @return true se a data for válida, false caso contrário
     */
    public static boolean isValidBirthDate(LocalDate dataNascimento, int idadeMinima, int idadeMaxima) {
        if (dataNascimento == null) {
            return false;
        }
        
        if (dataNascimento.isAfter(LocalDate.now())) {
            return false;
        }
        
        int idade = calcularIdade(dataNascimento);
        return isValidAge(idade, idadeMinima, idadeMaxima);
    }

    /**
     * Valida se uma string de data de nascimento é válida
     * @param dataNascimentoString A data de nascimento como string
     * @return true se a data for válida, false caso contrário
     */
    public static boolean isValidBirthDate(String dataNascimentoString) {
        try {
            LocalDate dataNascimento = parseData(dataNascimentoString);
            return isValidBirthDate(dataNascimento);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Converte string de data para LocalDate
     * @param dataString A data como string
     * @return LocalDate correspondente
     */
    public static LocalDate parseData(String dataString) {
        if (dataString == null || dataString.trim().isEmpty()) {
            throw new IllegalArgumentException("Data não pode ser nula ou vazia");
        }
        
        String dataLimpa = dataString.trim();
        
        for (DateTimeFormatter formatter : DATE_FORMATTERS) {
            try {
                return LocalDate.parse(dataLimpa, formatter);
            } catch (DateTimeParseException e) {
                // Continua tentando outros formatos
            }
        }
        
        throw new IllegalArgumentException("Formato de data inválido: " + dataString);
    }

    /**
     * Verifica se a pessoa é maior de idade (18 anos ou mais)
     * @param idade A idade em anos
     * @return true se for maior de idade
     */
    public static boolean isMaiorDeIdade(int idade) {
        return idade >= 18;
    }

    /**
     * Verifica se a pessoa é maior de idade a partir da data de nascimento
     * @param dataNascimento A data de nascimento
     * @return true se for maior de idade
     */
    public static boolean isMaiorDeIdade(LocalDate dataNascimento) {
        int idade = calcularIdade(dataNascimento);
        return isMaiorDeIdade(idade);
    }

    /**
     * Verifica se a pessoa é menor de idade
     * @param idade A idade em anos
     * @return true se for menor de idade
     */
    public static boolean isMenorDeIdade(int idade) {
        return idade < 18;
    }

    /**
     * Verifica se a pessoa é menor de idade a partir da data de nascimento
     * @param dataNascimento A data de nascimento
     * @return true se for menor de idade
     */
    public static boolean isMenorDeIdade(LocalDate dataNascimento) {
        int idade = calcularIdade(dataNascimento);
        return isMenorDeIdade(idade);
    }

    /**
     * Obtém a categoria de idade
     * @param idade A idade em anos
     * @return Categoria da idade
     */
    public static String getCategoriaIdade(int idade) {
        if (idade < 0) {
            return "Idade inválida";
        } else if (idade < 13) {
            return "Criança";
        } else if (idade < 18) {
            return "Adolescente";
        } else if (idade < 30) {
            return "Jovem Adulto";
        } else if (idade < 50) {
            return "Adulto";
        } else if (idade < 65) {
            return "Meia-idade";
        } else {
            return "Idoso";
        }
    }

    /**
     * Obtém a categoria de idade a partir da data de nascimento
     * @param dataNascimento A data de nascimento
     * @return Categoria da idade
     */
    public static String getCategoriaIdade(LocalDate dataNascimento) {
        int idade = calcularIdade(dataNascimento);
        return getCategoriaIdade(idade);
    }

    /**
     * Calcula quantos dias faltam para o próximo aniversário
     * @param dataNascimento A data de nascimento
     * @return Número de dias até o próximo aniversário
     */
    public static int diasParaAniversario(LocalDate dataNascimento) {
        LocalDate hoje = LocalDate.now();
        LocalDate proximoAniversario = dataNascimento.withYear(hoje.getYear());
        
        if (proximoAniversario.isBefore(hoje) || proximoAniversario.isEqual(hoje)) {
            proximoAniversario = proximoAniversario.plusYears(1);
        }
        
        return (int) java.time.temporal.ChronoUnit.DAYS.between(hoje, proximoAniversario);
    }

    /**
     * Verifica se é o aniversário da pessoa hoje
     * @param dataNascimento A data de nascimento
     * @return true se for aniversário hoje
     */
    public static boolean isAniversarioHoje(LocalDate dataNascimento) {
        LocalDate hoje = LocalDate.now();
        return dataNascimento.getMonth() == hoje.getMonth() && 
               dataNascimento.getDayOfMonth() == hoje.getDayOfMonth();
    }

    /**
     * Valida idade com resultado detalhado
     * @param idade A idade em anos
     * @param idadeMinima Idade mínima permitida
     * @param idadeMaxima Idade máxima permitida
     * @return Resultado da validação
     */
    public static ValidationResult validateAge(int idade, int idadeMinima, int idadeMaxima) {
        ValidationResult result = new ValidationResult();
        
        if (idade < 0) {
            result.addError("Idade não pode ser negativa");
            return result;
        }
        
        if (idade < idadeMinima) {
            result.addError("Idade mínima permitida: " + idadeMinima + " anos");
            return result;
        }
        
        if (idade > idadeMaxima) {
            result.addError("Idade máxima permitida: " + idadeMaxima + " anos");
            return result;
        }
        
        result.setValid(true);
        result.addInfo("Idade válida: " + idade + " anos");
        result.addInfo("Categoria: " + getCategoriaIdade(idade));
        
        if (isMaiorDeIdade(idade)) {
            result.addInfo("Maior de idade");
        } else {
            result.addInfo("Menor de idade");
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
