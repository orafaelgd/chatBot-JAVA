import java.util.*;

public class BaseConhecimento {
  private List<Intencao> intencoes = new ArrayList<>();

  public BaseConhecimento() {

    // Intenção 1 - Devolução
    intencoes.add(new Intencao(
        1,
        "Devolução",
        List.of("devolver", "entregar", "livro"),
        List.of(
            "Entregue o livro na recepção.",
            "Procure o bibliotecário.",
            "Você pode devolver o livro no balcão de atendimento.",
            "Deixe o livro com a equipe da biblioteca.",
            "Confira se todos os itens emprestados estão sendo devolvidos.")));

    // Intenção 2 - Empréstimo
    intencoes.add(new Intencao(
        2,
        "Empréstimo",
        List.of("emprestar", "pegar", "livro"),
        List.of(
            "Apresente sua carteirinha.",
            "Solicite o empréstimo na recepção.",
            "Escolha o livro e leve-o ao balcão para registrar o empréstimo.",
            "Para emprestar, informe sua matrícula à equipe da biblioteca.",
            "Confira o prazo de devolução antes de sair com o livro.")));

    // Intenção 3 - Consulta
    intencoes.add(new Intencao(
        3,
        "Consulta",
        List.of("consultar", "procurar", "livro"),
        List.of(
            "Informe o título do livro.",
            "Consulte nosso catálogo.",
            "Pesquise pelo título ou pelo nome do autor no catálogo.",
            "Se não encontrar o livro, peça ajuda à equipe da biblioteca.",
            "Você também pode buscar pelo assunto da obra.")));

    // Intenção 4 - Horário
    intencoes.add(new Intencao(
        4,
        "Horário",
        List.of("horário", "funcionamento", "abrir", "fechar"),
        List.of(
            "Funcionamos das 8h às 18h.",
            "A biblioteca fecha às 18h.",
            "O atendimento começa às 8h e termina às 18h.",
            "A biblioteca abre às 8h.",
            "Consulte a equipe para confirmar alterações no horário de funcionamento.")));

    // Intenção 5 - Renovação
    intencoes.add(new Intencao(
        5,
        "Renovação",
        List.of("renovar", "renovação", "prorrogar", "livro"),
        List.of(
            "Solicite a renovação antes do prazo de devolução.",
            "A renovação depende de o livro não estar reservado por outra pessoa.",
            "Informe sua matrícula e o título do livro para pedir a renovação.",
            "Procure a equipe da biblioteca para verificar se a renovação foi aprovada.")));

    // Intenção 6 - Reserva
    intencoes.add(new Intencao(
        6,
        "Reserva",
        List.of("reservar", "reserva", "reservado", "livro"),
        List.of(
            "Peça à equipe para reservar o livro disponível.",
            "Informe o título da obra que deseja reservar.",
            "A equipe avisará quando o livro reservado estiver disponível.",
            "Consulte as regras da biblioteca para saber por quanto tempo a reserva fica ativa.")));

    // Intenção 7 - Cadastro
    intencoes.add(new Intencao(
        7,
        "Cadastro",
        List.of("cadastrar", "cadastro", "carteirinha", "matrícula"),
        List.of(
            "Procure a recepção para fazer seu cadastro.",
            "Leve um documento de identificação para solicitar sua carteirinha.",
            "A equipe pode informar quais documentos são necessários para a matrícula.",
            "Depois do cadastro, você poderá solicitar empréstimos conforme as regras da biblioteca.")));
  }

  public List<Intencao> getIntencoes() {
    return intencoes;
  }
}
