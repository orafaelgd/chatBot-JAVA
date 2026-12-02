import java.util.*;

public class Intencao {
  private int id;
  private String nome;
  private List<String> palavrasAssociadas;
  private List<String> respostas;

  public Intencao(int id, String nome, List<String> palavrasAssociadas, List<String> respostas) {
    this.id = id;
    this.nome = nome;
    this.palavrasAssociadas = palavrasAssociadas;
    this.respostas = respostas;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public List<String> getPalavrasAssociadas() {
    return palavrasAssociadas;
  }

  public void setPalavrasAssociadas(List<String> palavrasAssociadas) {
    this.palavrasAssociadas = palavrasAssociadas;
  }

  public List<String> getRespostas() {
    return respostas;
  }

  public void setRespostas(List<String> respostas) {
    this.respostas = respostas;
  }

  @Override
  public String toString() {
    return "ID: " + id +
        "\nIntenção: " + nome +
        "\nPalavras associadas: " + palavrasAssociadas +
        "\nRespostas: " + respostas;
  }
}