package AtividadesSection03.ImplementacaoCompleta;

public class Produto {
    private String codigo;
    private String nome;
    private double preco;
    private String categoria;

    // Construtor vazio
    public Produto() {
    }

    // Construtor com parâmetros
    public Produto(String codigo, String nome, double preco, String categoria) {
        this.setCodigo(codigo);
        this.setNome(nome);
        this.setPreco(preco);
        this.setCategoria(categoria);
    }

    // Construtor para produtos sem categoria
    public Produto(String codigo, String nome, double preco) {
        this(codigo, nome, preco, "Geral");
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public String getCategoria() {
        return categoria;
    }

    // Setters com validação
    public void setCodigo(String codigo) {
        if (codigo != null && !codigo.trim().isEmpty()) {
            this.codigo = codigo.trim().toUpperCase();
        } else {
            throw new IllegalArgumentException("Código não pode ser nulo ou vazio");
        }
    }

    public void setNome(String nome) {
        if (nome != null && !nome.trim().isEmpty()) {
            this.nome = nome.trim();
        } else {
            throw new IllegalArgumentException("Nome não pode ser nulo ou vazio");
        }
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            throw new IllegalArgumentException("Preço não pode ser negativo");
        }
    }

    public void setCategoria(String categoria) {
        if (categoria != null && !categoria.trim().isEmpty()) {
            this.categoria = categoria.trim();
        } else {
            throw new IllegalArgumentException("Categoria não pode ser nula ou vazia");
        }
    }

    // Método para calcular preço com desconto
    public double calcularPrecoComDesconto(double percentualDesconto) {
        if (percentualDesconto < 0 || percentualDesconto > 100) {
            throw new IllegalArgumentException("Percentual de desconto deve estar entre 0 e 100");
        }
        
        double desconto = this.preco * (percentualDesconto / 100.0);
        return this.preco - desconto;
    }

    // Método para calcular preço com desconto fixo
    public double calcularPrecoComDescontoFixo(double valorDesconto) {
        if (valorDesconto < 0) {
            throw new IllegalArgumentException("Valor do desconto não pode ser negativo");
        }
        if (valorDesconto > this.preco) {
            throw new IllegalArgumentException("Valor do desconto não pode ser maior que o preço");
        }
        
        return this.preco - valorDesconto;
    }

    // Método para verificar se o produto está em promoção
    public boolean estaEmPromocao(double precoPromocao) {
        return precoPromocao < this.preco;
    }

    @Override
    public String toString() {
        return String.format("Produto [Código: %s, Nome: %s, Preço: R$ %.2f, Categoria: %s]", 
                           codigo, nome, preco, categoria);
    }

    // Método para exibir informações detalhadas
    public String exibirInformacoesDetalhadas() {
        return String.format(
            "===== INFORMAÇÕES DO PRODUTO =====\n" +
            "Código: %s\n" +
            "Nome: %s\n" +
            "Preço: R$ %.2f\n" +
            "Categoria: %s\n" +
            "=================================",
            codigo, nome, preco, categoria);
    }

    // Método para comparar produtos pelo preço
    public int compararPorPreco(Produto outroProduto) {
        if (outroProduto == null) {
            throw new IllegalArgumentException("Produto para comparação não pode ser nulo");
        }
        
        return Double.compare(this.preco, outroProduto.preco);
    }
}
