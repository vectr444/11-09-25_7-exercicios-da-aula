package Complementares.NovosUsuarios;

import ProjetoSection04.Usuario;

public class UsuarioExterno extends Usuario {
    private String instituicao;
    private String tipoVinculo;
    private String areaInteresse;
    private boolean temAcessoEspecial;

    // Construtor
    public UsuarioExterno(String nome, String email, String id, String instituicao, 
                         String tipoVinculo, String areaInteresse, boolean temAcessoEspecial) {
        super(nome, email, id);
        this.setInstituicao(instituicao);
        this.setTipoVinculo(tipoVinculo);
        this.setAreaInteresse(areaInteresse);
        this.temAcessoEspecial = temAcessoEspecial;
    }

    // Implementação do método abstrato
    @Override
    public int getLimiteEmprestimos() {
        // Usuários externos têm limite baseado no tipo de vínculo e acesso especial
        int limiteBase = 2; // Limite base para usuários externos
        
        // Ajuste por tipo de vínculo
        switch (tipoVinculo.toLowerCase()) {
            case "pesquisador":
            case "doutorando":
            case "pós-doutorando":
            case "pos-doutorando":
                limiteBase = 4;
                break;
            case "mestrando":
                limiteBase = 3;
                break;
            case "graduando":
            case "estudante":
                limiteBase = 2;
                break;
            case "professor visitante":
                limiteBase = 5;
                break;
            default:
                limiteBase = 2;
        }
        
        // Bônus por acesso especial
        if (temAcessoEspecial) {
            limiteBase += 1;
        }
        
        return limiteBase;
    }

    @Override
    public String getTipoUsuario() {
        return "Usuário Externo";
    }

    // Getters e Setters específicos
    public String getInstituicao() {
        return instituicao;
    }

    public void setInstituicao(String instituicao) {
        if (instituicao != null && !instituicao.trim().isEmpty()) {
            this.instituicao = instituicao.trim();
        } else {
            throw new IllegalArgumentException("Instituição não pode ser nula ou vazia");
        }
    }

    public String getTipoVinculo() {
        return tipoVinculo;
    }

    public void setTipoVinculo(String tipoVinculo) {
        if (tipoVinculo != null && !tipoVinculo.trim().isEmpty()) {
            this.tipoVinculo = tipoVinculo.trim();
        } else {
            throw new IllegalArgumentException("Tipo de vínculo não pode ser nulo ou vazio");
        }
    }

    public String getAreaInteresse() {
        return areaInteresse;
    }

    public void setAreaInteresse(String areaInteresse) {
        if (areaInteresse != null && !areaInteresse.trim().isEmpty()) {
            this.areaInteresse = areaInteresse.trim();
        } else {
            throw new IllegalArgumentException("Área de interesse não pode ser nula ou vazia");
        }
    }

    public boolean isTemAcessoEspecial() {
        return temAcessoEspecial;
    }

    public void setTemAcessoEspecial(boolean temAcessoEspecial) {
        this.temAcessoEspecial = temAcessoEspecial;
    }

    // Métodos específicos do usuário externo
    public void pesquisar() {
        System.out.println(nome + " está pesquisando na área de " + areaInteresse);
    }

    public void solicitarAcessoEspecial() {
        if (!temAcessoEspecial) {
            System.out.println(nome + " está solicitando acesso especial à biblioteca");
        } else {
            System.out.println(nome + " já possui acesso especial");
        }
    }

    public boolean isPesquisador() {
        String vinculoLower = tipoVinculo.toLowerCase();
        return vinculoLower.contains("pesquisador") || 
               vinculoLower.contains("doutorando") || 
               vinculoLower.contains("pós-doutorando") ||
               vinculoLower.contains("pos-doutorando");
    }

    public boolean isEstudanteExterno() {
        String vinculoLower = tipoVinculo.toLowerCase();
        return vinculoLower.contains("graduando") || 
               vinculoLower.contains("mestrando") || 
               vinculoLower.contains("estudante");
    }

    public boolean isProfessorVisitante() {
        return tipoVinculo.toLowerCase().contains("professor visitante");
    }

    public String obterInformacoesExternas() {
        return String.format("Instituição: %s | Vínculo: %s | Área: %s | Acesso Especial: %s",
                           instituicao, tipoVinculo, areaInteresse, 
                           temAcessoEspecial ? "Sim" : "Não");
    }

    public void renovarAcesso() {
        System.out.println("Acesso de " + nome + " renovado por mais 6 meses");
    }

    @Override
    public String toString() {
        return String.format("UsuarioExterno{id='%s', nome='%s', instituicao='%s', limite=%d}",
                           id, nome, instituicao, getLimiteEmprestimos());
    }
}
