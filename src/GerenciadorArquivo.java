import java.io.*;

public class GerenciadorArquivo {

  public void salvaPalavra(String palavra) {

    try {
      // abre o arquivo sem apagar o conteúdo anterior
      FileWriter arquivo = new FileWriter("palavrasDesconhecidas.txt", true);
      BufferedWriter escritor = new BufferedWriter(arquivo);

      // escreve a palavra e pula uma linha
      escritor.write(palavra);
      escritor.newLine();

      // fecha o arquivo
      escritor.close();

    } catch (IOException e) {
      System.out.println("Erro ao escrever no arquivo.");
    }
  }
}