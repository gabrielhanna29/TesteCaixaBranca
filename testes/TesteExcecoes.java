
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TesteExcecoes {

    // Prepara o arquivo CSV para cada teste.
    private static void prepararEstoque(String conteudo)
            throws IOException {

        try (FileWriter arquivo = new FileWriter("estoque.csv")) {
            arquivo.write(conteudo);
        }
    }

    // Executa uma consulta e apresenta o resultado ou a exceção.
    private static void testarConsulta(String codigo) {

        EstoqueArquivo estoque = new EstoqueArquivo();

        try {
            System.out.println("Observado: "
                    + estoque.consultarQuantidade(codigo));

        } catch (Exception e) {
            System.out.println("Observado: "
                    + e.getClass().getSimpleName());
            System.out.println("Mensagem: " + e.getMessage());
        }
    }

    public static void main(String[] args) throws Exception {

        String dados = "P001,10\nP002,5\nP003,0\n";

        System.out.println("\nCT04 - Arquivo inexistente");
        File arquivo = new File("estoque.csv");

        if (arquivo.exists() && !arquivo.delete()) {
            throw new IOException("Nao foi possivel excluir o CSV.");
        }

        System.out.println("Esperado: IOException");
        testarConsulta("P001");

        System.out.println("CT01 - Arquivo vazio");
        prepararEstoque("");
        System.out.println("Esperado: 0");
        testarConsulta("P001");

        System.out.println("\nCT07 - Codigo vazio");
        prepararEstoque(dados);
        System.out.println("Esperado: IllegalArgumentException");
        testarConsulta("");

        System.out.println("\nCT08 - Codigo nulo");
        prepararEstoque(dados);
        System.out.println("Esperado: IllegalArgumentException");
        testarConsulta(null);

        System.out.println("\nCT09 - Quantidade invalida");
        prepararEstoque("P001,abc\n");
        System.out.println("Esperado: IOException");
        testarConsulta("P001");

        System.out.println("\nCT10 - Linha incompleta");
        prepararEstoque("P001\n");
        System.out.println("Esperado: IOException");
        testarConsulta("P001");

        System.out.println("\nCT13 - Falha na abertura da movimentacao");
        prepararEstoque(dados);

        File movimentacao = new File("movimentacoes.txt");

        if (movimentacao.exists() && !movimentacao.delete()) {
            throw new IOException("Nao foi possivel excluir o arquivo.");
        }

        if (!movimentacao.mkdir()) {
            throw new IOException("Nao foi possivel criar a pasta de teste.");
        }

        System.out.println("Esperado: Falha comunicada");

        try {
            EstoqueArquivo estoque = new EstoqueArquivo();

            System.out.println("Observado: "
                    + estoque.registrarSaida("P001", 3));

        } catch (Exception e) {
            System.out.println("Observado: "
                    + e.getClass().getSimpleName());
            System.out.println("Mensagem: " + e.getMessage());

        } finally {
            movimentacao.delete();
            prepararEstoque(dados);
        }
    }
}

