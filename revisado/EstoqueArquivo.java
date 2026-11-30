
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class EstoqueArquivo {

    private String ultimaMovimentacao = "";

    private final String arquivoEstoque = "estoque.csv";
    private final String arquivoMovimentacoes = "movimentacoes.txt";

    // Valida o código do produto.
    private void validarCodigo(String codigo) {

        if (codigo == null || codigo.isBlank()
                || codigo.contains(",")
                || codigo.contains("\n")
                || codigo.contains("\r")) {

            throw new IllegalArgumentException("Código inválido.");
        }
    }

    // Realiza a leitura e a validação dos dados do estoque.
    private ArrayList<String> carregarEstoque() throws IOException {

        ArrayList<String> linhas = new ArrayList<>();
        ArrayList<String> codigos = new ArrayList<>();

        try (BufferedReader leitor = new BufferedReader(
                new FileReader(arquivoEstoque))) {

            String linha;

            while ((linha = leitor.readLine()) != null) {

                String[] colunas = linha.split(",", -1);

                if (colunas.length != 2) {
                    throw new IOException("Linha inválida no estoque.");
                }

                validarCodigo(colunas[0]);

                int quantidade;

                try {
                    quantidade = Integer.parseInt(colunas[1]);
                } catch (NumberFormatException e) {
                    throw new IOException("Quantidade inválida no estoque.", e);
                }

                if (quantidade < 0) {
                    throw new IOException("Estoque com quantidade negativa.");
                }

                if (codigos.contains(colunas[0])) {
                    throw new IOException("Código de produto duplicado.");
                }

                codigos.add(colunas[0]);
                linhas.add(linha);
            }
        }

        return linhas;
    }

    // Consulta a quantidade disponível de um produto.
    public int consultarQuantidade(String codigo) throws IOException {

        validarCodigo(codigo);

        ArrayList<String> linhas = carregarEstoque();

        for (String linha : linhas) {

            String[] colunas = linha.split(",");

            if (colunas[0].equals(codigo)) {
                return Integer.parseInt(colunas[1]);
            }
        }

        return 0;
    }

    // Salva as informações atualizadas no arquivo de estoque.
    private void salvarEstoque(ArrayList<String> linhas)
            throws IOException {

        try (FileWriter escrita = new FileWriter(arquivoEstoque)) {

            for (String linha : linhas) {
                escrita.write(linha + "\n");
            }
        }
    }

    // Registra uma saída e atualiza a quantidade em estoque.
    public boolean registrarSaida(String codigo, int quantidade)
            throws IOException {

        validarCodigo(codigo);

        if (quantidade <= 0) {
            return false;
        }

        ArrayList<String> linhas = carregarEstoque();

        for (int i = 0; i < linhas.size(); i++) {

            String[] colunas = linhas.get(i).split(",");

            if (colunas[0].equals(codigo)) {

                int disponivel = Integer.parseInt(colunas[1]);

                if (quantidade > disponivel) {
                    return false;
                }

                int novoEstoque = disponivel - quantidade;

                linhas.set(i, codigo + "," + novoEstoque);

                salvarEstoque(linhas);

                try (FileWriter escrita = new FileWriter(
                        arquivoMovimentacoes, true)) {

                    escrita.write(codigo + "," + quantidade + "\n");
                }

                ultimaMovimentacao = codigo;

                return true;
            }
        }

        return false;
    }

    // Retorna o código da última movimentação realizada.
    public String getUltimaMovimentacao() {
        return ultimaMovimentacao;
    }
}
