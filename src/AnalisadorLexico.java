import java.util.*;

// Consulta o Dicionário e mantém a palavra reconhecida 
// As não conhecidas ele manda para o arquivo

public class AnalisadorLexico extends Analisador {
  private Dicionario dicionario = new Dicionario();
  private GerenciadorArquivo arquivo = new GerenciadorArquivo();

  public List<String> buscaDicionario(List<String> pala) {

    List<String> listaPalavras = new ArrayList<>();

    for (String p : pala) {
      if (dicionario.verificaExistencia(p)) {
        listaPalavras.add(p);
      } else {
        arquivo.salvaPalavra(p);
      }
    }

    return listaPalavras;
  }

  @Override
  public List<String> analisar(List<String> palavras) {
    return buscaDicionario(palavras);
  }
}

// ===== TESTE =====
// public static void main(String[] args) throws Exception {
// AnalisadorLexico an = new AnalisadorLexico();
// List<String> palavras = new ArrayList<>(List.of());

// System.out.println(an.buscaDicionario(palavras));
// }