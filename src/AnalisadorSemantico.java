import java.util.*;


public class AnalisadorSemantico {
  private BaseConhecimento baseConhecimento = new BaseConhecimento();

  public Intencao identificaIntencao(List<String> assinaturaLexica, List<String> assinaturaSintatica) {

    int maiorPontuacao = 0;
    Intencao intencaoSelecionada = null;

    // percorre todas as intenções da base de conhecimento
    for (Intencao intencao : baseConhecimento.getIntencoes()) {

      int pontuacao = 0;

      // percorre as palavras da assinatura léxica
      for (int i = 0; i < assinaturaLexica.size(); i++) {

        String palavra = assinaturaLexica.get(i);
        String classificacao = assinaturaSintatica.get(i);

        // verifica se a palavra está associada à intenção
        if (intencao.getPalavrasAssociadas().contains(palavra)) {

          if (classificacao.equals("VERBO")) {
            pontuacao += 2;
          } else {
            pontuacao += 1;
          }
        }
      }

      // verifica se a intenção atual possui a maior pontuação
      if (pontuacao > maiorPontuacao) {
        maiorPontuacao = pontuacao;
        intencaoSelecionada = intencao;

      } else if (pontuacao == maiorPontuacao) {
        intencaoSelecionada = null;
      }
    }

    return intencaoSelecionada;
  }
}