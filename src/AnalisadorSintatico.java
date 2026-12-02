import java.util.*;

// Consulta a classificação das Palavras ( VERBO, SUBSTANTIVO ...)
// E verifica a sequência em RegrasGramaticais

public class AnalisadorSintatico extends Analisador {
  private Dicionario consultadicionario = new Dicionario();
  private RegrasGramaticais verificaRegraGramatical = new RegrasGramaticais();

  public List<String> retornaAssinatura(List<String> listaRecebida) {

    List<String> listaClassificacao = new ArrayList<>();

    for (String palavraLista : listaRecebida) {
      listaClassificacao.add(consultadicionario.consultarClassificacao(palavraLista));
    }

    if (verificaRegraGramatical.comparaSequencia(listaClassificacao)) {
      return listaClassificacao;
    }

    return List.of();
  }

  @Override
  public List<String> analisar(List<String> palavras) {
    return retornaAssinatura(palavras);
  }
}