import java.util.*;
import java.util.Map.Entry;

public class RegrasGramaticais {
  private final Map<Integer, List<String>> estrutura = Map.of(
      1, List.of("VERBO", "SUBSTANTIVO"),
      2, List.of("VERBO", "ARTIGO", "SUBSTANTIVO"),
      3, List.of("VERBO", "NUMERAL", "SUBSTANTIVO"),
      4, List.of("VERBO", "SUBSTANTIVO", "ADVERBIO"),
      5, List.of("SUBSTANTIVO"),
      6, List.of("SUBSTANTIVO", "VERBO"));

  public boolean comparaSequencia(List<String> classificacao) {

    for (Entry<Integer, List<String>> i : estrutura.entrySet()) {
      if (classificacao.equals(i.getValue())) {
        return true;
      }
    }

    return false;
  }

}
