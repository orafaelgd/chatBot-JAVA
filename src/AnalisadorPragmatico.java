import java.util.*;

// Recebe a intenção identificada, acessa suas respostas e escolhe uma aleatoriamente
public class AnalisadorPragmatico {

  public String selecionaResposta(Intencao intencao) {

    // pega a lista de respostas da intenção recebida
    List<String> respostas = intencao.getRespostas();

    // sorteia uma posição da lista
    Random random = new Random();
    int posicao = random.nextInt(respostas.size());

    // retorna a resposta da posição sorteada
    return respostas.get(posicao);
  }
}