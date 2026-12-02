import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ProcessadorTexto processador = new ProcessadorTexto();
        Analisador lexico = new AnalisadorLexico();
        Analisador sintatico = new AnalisadorSintatico();
        AnalisadorSemantico semantico = new AnalisadorSemantico();
        AnalisadorPragmatico pragmatico = new AnalisadorPragmatico();

        System.out.println("Bem-vindo ao Chatbot da Biblioteca!");
        System.out.println("Digite 'sair' para encerrar.");

        while (true) {

            System.out.print("\nVocê: ");
            String frase = scanner.nextLine();

            if (frase.equalsIgnoreCase("sair")) {
                break;
            }

            // Processamento do texto
            List<String> palavras = processador.separarPalavras(frase);

            // Análise léxica
            List<String> assinaturaLexica = lexico.analisar(palavras);

            // Análise sintática
            List<String> assinaturaSintatica = sintatico.analisar(assinaturaLexica);

            if (assinaturaSintatica.isEmpty()) {
                System.out.println("Chatbot: Reformule sua pergunta.");
                continue;
            }

            // Análise semântica
            Intencao intencao = semantico.identificaIntencao(assinaturaLexica, assinaturaSintatica);

            if (intencao == null) {
                System.out.println("Chatbot: Não compreendi sua intenção.");
                continue;
            }

            // Análise pragmática
            String resposta = pragmatico.selecionaResposta(intencao);

            System.out.println("Chatbot: " + resposta);
        }

        scanner.close();
    }
}