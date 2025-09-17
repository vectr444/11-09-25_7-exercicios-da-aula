package AtividadesSection03.CorrigirClasse;

public class Pessoa {
  private String nome;
  private int idade;
  private double altura;

  // Construtor padrão
  public Pessoa() {
  }

  // Construtor com parâmetros
  public Pessoa(String nome, int idade, double altura) {
    this.nome = nome;
    this.setIdade(idade);
    this.setAltura(altura);
  }

  // Getters
  public String getNome() {
    return nome;
  }

  public int getIdade() {
    return idade;
  }

  public double getAltura() {
    return altura;
  }

  // Setters com validação
  public void setNome(String nome) {
    if (nome != null && !nome.trim().isEmpty()) {
      this.nome = nome;
    } else {
      throw new IllegalArgumentException("Nome não pode ser nulo ou vazio");
    }
  }

  public void setIdade(int idade) {
    if (idade >= 0 && idade <= 150) {
      this.idade = idade;
    } else {
      throw new IllegalArgumentException("Idade deve estar entre 0 e 150 anos");
    }
  }

  public void setAltura(double altura) {
    if (altura > 0 && altura <= 3.0) {
      this.altura = altura;
    } else {
      throw new IllegalArgumentException("Altura deve estar entre 0 e 3.0 metros");
    }
  }

  @Override
  public String toString() {
    return "Pessoa{" +
           "nome='" + nome + '\'' +
           ", idade=" + idade +
           ", altura=" + altura +
           '}';
  }
}
