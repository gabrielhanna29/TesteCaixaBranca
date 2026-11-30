
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TesteEstoque {

    // Restaura o estoque antes de cada teste.
    private static void prepararEstoque() throws IOException {

        try (FileWriter arquivo = new FileWriter("estoque.csv")) {
            arquivo.write("P001,10\n");
            arquivo.write("P002,5\n");
            arquivo.write("P003,0\n");
        }

        // Limpa as movimentações anteriores.
        try (FileWriter arquivo = new FileWriter("movimentacoes.txt")) {
            arquivo.write("");
        }
    }

    public static void main(String[] args) throws Exception {

        EstoqueArquivo estoque = new EstoqueArquivo();


        prepararEstoque();
        System.out.println("CT03 - Consultar produto existente");
        System.out.println("Esperado: 10");
        System.out.println("Observado: " + estoque.consultarQuantidade("P001"));

        prepararEstoque();
        System.out.println("\nCT02 - Consultar produto inexistente");
        System.out.println("Esperado: 0");
        System.out.println("Observado: " + estoque.consultarQuantidade("P999"));

        prepararEstoque();
        System.out.println("\nCT06 - Consultar estoque zerado");
        System.out.println("Esperado: 0");
        System.out.println("Observado: " + estoque.consultarQuantidade("P003"));

        prepararEstoque();
        System.out.println("\nCT11 - Saida maior que o estoque");
        System.out.println("Esperado: false");
        System.out.println("Observado: " + estoque.registrarSaida("P001", 15));

        prepararEstoque();
        System.out.println("\nCT12 - Saida valida");
        System.out.println("Esperado: true");
        System.out.println("Observado: " + estoque.registrarSaida("P001", 3));

        prepararEstoque();
        System.out.println("\nCT15 - Saida igual ao estoque");
        System.out.println("Esperado: true");
        System.out.println("Observado: " + estoque.registrarSaida("P001", 10));

        prepararEstoque();
        System.out.println("\nCT16 - Saida com quantidade zero");
        System.out.println("Esperado: false");
        System.out.println("Observado: " + estoque.registrarSaida("P001", 0));

        prepararEstoque();
        System.out.println("\nCT17 - Saida com quantidade negativa");
        System.out.println("Esperado: false");
        System.out.println("Observado: " + estoque.registrarSaida("P001", -2));

        prepararEstoque();
        System.out.println("\nCT18 - Saida de produto sem estoque");
        System.out.println("Esperado: false");
        System.out.println("Observado: " + estoque.registrarSaida("P003", 1));

        prepararEstoque();
        System.out.println("\nCT19 - Saida de produto inexistente");
        System.out.println("Esperado: false");
        System.out.println("Observado: " + estoque.registrarSaida("P999", 1));

        prepararEstoque();
        System.out.println("\nCT20 - Atualizacao do estoque");
        estoque.registrarSaida("P001", 3);
        System.out.println("Esperado: 7");
        System.out.println("Observado: " + estoque.consultarQuantidade("P001"));

        prepararEstoque();

System.out.println("\nCT21 - Verificar registro da movimentacao");

EstoqueArquivo novoEstoque = new EstoqueArquivo();

novoEstoque.registrarSaida("P001", 3);

String movimentacao = Files.readString(
        Path.of("movimentacoes.txt")).trim();

System.out.println("Esperado: P001,3");
System.out.println("Observado: " + movimentacao);

System.out.println("\nCT22 - Verificar ultima movimentacao");

System.out.println("Esperado: P001");
System.out.println("Observado: "
        + novoEstoque.getUltimaMovimentacao());
    }
}
