import java.util.*;


// Cria uma List com as palavras padronizando todas elas
public class ProcessadorTexto {
  private List<String> palavras;

  ProcessadorTexto() {
    palavras = new ArrayList<>();
  }

  public List<String> separarPalavras(String frase) throws IllegalArgumentException {

    if (frase == "" || frase == " ") {
      throw new IllegalArgumentException("Erro: Nenhum argumento foi informado...");
    }

    // define um aux e deixa tudo minúsculo.
    String aux = frase.toLowerCase();

    // remove espaços em branco.
    aux = aux.trim();

    // remove as pontuações.
    aux = aux.replace(",", " ").replaceAll("\\p{P}", "");

    // separa a adiciona na List as palavras.
    palavras = List.of(aux.split("\\s+"));

    return palavras;
  }
}
