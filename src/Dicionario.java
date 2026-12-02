import java.util.*;
import java.util.Map.Entry;

public class Dicionario {
  private final Map<String, List<String>> categorias = Map.of(
      "VERBO", List.of(
          "devolver", "entregar", "emprestar", "pegar", "consultar", "procurar",
          "abrir", "fechar", "renovar", "prorrogar", "reservar", "cadastrar"),
      "SUBSTANTIVO", List.of(
          "livro", "biblioteca", "horário", "funcionamento", "renovação", "reserva",
          "cadastro", "carteirinha", "matrícula"),
      "ADJETIVO", List.of("reservado"),
      "ARTIGO", List.of("um", "uma", "o", "a", "os", "as", "uns", "umas"),
      "ADVERBIO", List.of("amanhã", "hoje", "ontem", "agora", "depois"),
      "NUMERAL", List.of("dois", "três", "quatro", "cinco", "seis", "sete", "oito", "nove", "dez"));

  public boolean verificaExistencia(String palavra) {
    // Primeiro FOR --> ele percorre as KEYs do map
    for (List<String> entrada : categorias.values()) {

      // Segundo FOR --> ele percorre a List que está no value do Map
      for (String i : entrada) {
        if (i.equals(palavra)) {
          return true;
        }
      }
    }
    return false;
  }

  public String consultarClassificacao(String palavra) {

    // Percorro o Map novamente pegando a Key e os Values
    for (Entry<String, List<String>> mapPalavras : categorias.entrySet()) {
      String keyMap = mapPalavras.getKey();

      // Outro for para percorrer os valores da List e verificar se a palavra inserida
      // está no Velue do Map
      // Caso esteja em retorno a Key correspondente
      for (String p : mapPalavras.getValue()) {
        if (p.equals(palavra)) {
          return keyMap;
        }
      }
    }

    return "Desconhecido...";
  }

  // ===== TESTES =====
  // public static void main(String[] args) throws Exception {
  // Dicionario dc = new Dicionario();

  // System.out.println(dc.verificaExistencia("devolver"));
  // System.out.println(dc.verificaExistencia("biblioteca"));
  // System.out.println(dc.verificaExistencia("computador"));

  // System.out.println(dc.consultarClassificacao("devolver"));
  // System.out.println(dc.consultarClassificacao("livro"));
  // System.out.println(dc.consultarClassificacao("amanhã"));
  // System.out.println(dc.consultarClassificacao("computador"));
  // }
}

// ======= EXEMPLO DE SIMPLIFICAÇÃO =======
// Map<String, String> test = Map.of(
// "devolver", "VERBO", "livro", "SUBSTANTIVO");

// public boolean verificaExistenciaaaa(String palavra) {
// for (Entry<String, String> entrada : test.entrySet()) {
// if (palavra.equals(entrada.getKey())) {
// return true;
// }
// }

// return false;
// }
