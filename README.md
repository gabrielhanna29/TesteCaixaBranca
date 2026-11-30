
# Projeto EstoqueArquivo — Teste de Caixa Branca

> Projeto acadêmico desenvolvido com foco em Qualidade de Software, Testes de Caixa Branca, Análise Estática, Refatoração, Documentação e Versionamento.

---

## 1. Identificação do Projeto

**Projeto:** EstoqueArquivo  
**Contexto:** Cenário 2 — Controle de estoque por arquivo CSV  
**Aluno:** Gabriel de Oliveira Hanna
**RA:** 251830  
**Curso:** Análise e Desenvolvimento de Sistemas  
**Disciplina:** UI/UX  
**Professor:** Daniel Ohata  
**Semestre:** 2026.4

---

# 2. Visão Geral

O projeto consiste na análise e refatoração de um código legado desenvolvido em Java, responsável pelo controle de estoque utilizando um arquivo CSV.

O módulo possui funcionalidades relacionadas a:

- consulta da quantidade disponível de produtos;
- registro de saídas de produtos;
- atualização do estoque;
- armazenamento das movimentações;
- consulta da última movimentação realizada.

Além do funcionamento correto das operações, o projeto aplica práticas de qualidade de software relacionadas a:

- análise estática;
- testes de caixa branca;
- complexidade ciclomática;
- tratamento de erros;
- refatoração;
- documentação;
- versionamento;
- manutenção de código.

---

# 3. Problema

Durante a análise do código original de controle de estoque, foram identificados problemas relacionados à qualidade, segurança e confiabilidade do sistema.

Entre os principais problemas encontrados, destacam-se:

- ausência de validação das entradas;
- aceitação de quantidades negativas ou iguais a zero;
- ausência de fechamento dos arquivos;
- tratamento inadequado de exceções;
- ausência de atualização do estoque;
- falhas no registro das movimentações;
- ausência de validação dos dados do arquivo CSV.

O desafio consiste, portanto, em identificar e reproduzir essas falhas, desenvolver uma versão revisada do código e aplicar boas práticas de Engenharia de Software.

---

# 4. Objetivo

## 4.1 Objetivo Geral

Analisar, testar e refatorar um código Java legado de controle de estoque, aplicando técnicas de teste de caixa branca e práticas de qualidade de software.

## 4.2 Objetivos Técnicos

- realizar a análise estática do código original;
- identificar problemas de qualidade e segurança;
- construir grafos de fluxo de controle;
- calcular a complexidade ciclomática;
- identificar caminhos básicos independentes;
- desenvolver testes repetíveis;
- tratar entradas inválidas;
- melhorar o tratamento de exceções;
- preservar o código original;
- desenvolver uma versão revisada;
- comparar os resultados das duas versões;
- registrar evidências dos testes;
- utilizar Git e GitHub;
- manter documentação técnica no README.

---

# 5. Escopo Funcional

| **ID** | **Funcionalidade** | **Descrição** | **Status** |
| ------ | ------------------ | ------------- | ---------- |
| RF01 | Consulta de estoque | Consulta a quantidade disponível de um produto | OK |
| RF02 | Registro de saída | Registra a saída de produtos | OK |
| RF03 | Atualização de estoque | Atualiza a quantidade após uma saída bem-sucedida | OK |
| RF04 | Validação de quantidade | Impede saídas com quantidades inválidas ou superiores ao estoque | OK |
| RF05 | Validação de código | Impede a utilização de códigos inválidos | OK |
| RF06 | Registro de movimentação | Armazena as movimentações em um arquivo de texto | OK |
| RF07 | Última movimentação | Retorna o código da última movimentação realizada | OK |
| RF08 | Validação do CSV | Identifica registros inválidos e códigos duplicados | OK |

---

# 6. Requisitos Não Funcionais

| **ID** | **Categoria** | **Requisito** |
| ------ | ------------- | ------------- |
| RNF01 | Qualidade | O código deve possuir organização e legibilidade |
| RNF02 | Testabilidade | As operações devem possuir testes repetíveis |
| RNF03 | Manutenção | O código deve possuir responsabilidades bem definidas |
| RNF04 | Documentação | O projeto deve possuir documentação técnica |
| RNF05 | Versionamento | O projeto deve utilizar Git e GitHub |
| RNF06 | Confiabilidade | As falhas devem ser comunicadas adequadamente |
| RNF07 | Segurança | As entradas e os registros do arquivo devem ser validados |
| RNF08 | Gerenciamento de recursos | Os arquivos devem ser fechados após sua utilização |

---

# 7. Tecnologias Utilizadas

| **Tecnologia** | **Versão** | **Utilização** |
| -------------- | ---------- | -------------- |
| Java | 21.0.6 | Desenvolvimento |
| JDK | 21.0.6 | Compilação e execução |
| Git | 2.51.0 | Controle de versão |
| GitHub | — | Repositório remoto |
| Microsoft Excel | — | Plano de testes |
| CSV | — | Armazenamento dos dados de estoque |
| TXT | — | Armazenamento das movimentações |
| Visual Studio Code | 1.144.0 | Ambiente de desenvolvimento |

---

# 8. Estrutura do Projeto

```text
TesteCaixaBranca/
│
├── original/
│   ├── EstoqueArquivo.java
│   └── estoque.csv
│
├── revisado/
│   ├── EstoqueArquivo.java
│   └── estoque.csv
│
├── testes/
│   ├── TesteEstoque.java
│   └── TesteExcecoes.java
│
├── diagramas/
│   └── Grafos de fluxo de controle
│
├── evidencias/
│   ├── testes_original.png
│   ├── testes_revisado.png
│   ├── erro_fechamento_arquivo_original.png
│   ├── testes_excecoes_original.png
│   ├── testes_excecoes_revisado.png
│   ├── testes_complementares_original_1.png
│   ├──testes_complementares_original_2.png
│   ├──testes_complementares_revisado_1.png
│   └── testes_complementares_revisado_2.png
│    
│
├── PLANO DE TESTE.xlsx
├── documentacao/
│   └── README.md
└── .gitignore
```


---

# 9. Análise Estática

A análise estática foi realizada por meio da inspeção do código-fonte original, identificando possíveis problemas sem a necessidade de executar inicialmente o programa.

Foram avaliados aspectos relacionados à qualidade, segurança, confiabilidade, tratamento de exceções e manutenção do código.

| **ID** | **Problema identificado** | **Impacto** | **Severidade** |
| ------ | ------------------------- | ----------- | -------------- |
| P01 | Ausência de fechamento dos arquivos | Possibilidade de bloqueio de arquivos e falhas de gravação | Média |
| P02 | Ausência de validação das quantidades | Aceitação de valores negativos ou iguais a zero | Alta |
| P03 | Ausência de validação do CSV | Possibilidade de exceções durante a leitura | Alta |
| P04 | Estoque não atualizado | Inconsistência nas quantidades disponíveis | Alta |
| P05 | Exceções ignoradas | Dificuldade de identificar e tratar falhas | Alta |
| P06 | Ausência de validação do código | Aceitação de códigos inválidos | Média |
| P07 | Retorno zero ambíguo | Dificuldade de distinguir situações diferentes | Média |
| P08 | Possibilidade de códigos duplicados | Inconsistência nos registros | Média |
| P09 | Concentração de responsabilidades | Dificuldade de manutenção | Média |
| P10 | Falta de documentação | Dificuldade de compreensão do código | Baixa |

A análise detalhada encontra-se na aba CAIXA BRANCA (ESTÁTICO) da planilha:

[PLANO DE TESTE.xlsx](./PLANO%20DE%20TESTE.xlsx)

---

# 10. Grafos de Fluxo de Controle

Foram construídos grafos de fluxo de controle para os dois principais métodos do código original.

Os grafos representam as instruções, estruturas de decisão, repetições, retornos e caminhos alternativos de exceção considerados na análise.

## 10.1 Método consultarQuantidade()

| **Nó** | **Descrição** |
| ------ | ------------- |
| 1 | Início |
| 2 | Inicialização da variável quantidade |
| 3 | Abertura do arquivo CSV |
| 4 | Declaração da variável linha |
| 5 | Verificação da condição do while |
| 6 | Separação das colunas |
| 7 | Comparação do código do produto |
| 8 | Conversão da quantidade |
| 9 | Interrupção do laço com break |
| 10 | Tratamento da IOException |
| 11 | Retorno da quantidade |
| 12 | Fim |

## 10.2 Método registrarSaida()

| **Nó** | **Descrição** |
| ------ | ------------- |
| 1 | Início |
| 2 | Consulta da quantidade disponível |
| 3 | Verificação da quantidade solicitada |
| 4 | Abertura do arquivo de movimentações |
| 5 | Escrita da movimentação |
| 6 | Atualização da última movimentação |
| 7 | Retorno true |
| 8 | Tratamento da IOException |
| 9 | Retorno false |
| 10 | Fim |

Os grafos desenvolvidos encontram-se na pasta:

[Diagramas de fluxo de controle](./diagramas)

---

# 11. Complexidade Ciclomática

A complexidade ciclomática é uma métrica utilizada para identificar a quantidade de caminhos linearmente independentes existentes no fluxo de controle de um código.

A fórmula utilizada foi:

V(G) = E - N + 2P

Onde:

- V(G): complexidade ciclomática;
- E: número de arestas;
- N: número de nós;
- P: número de componentes conectados.

Cada método analisado possui um componente conectado.

Na modelagem, foram considerados os caminhos alternativos de exceção na abertura, leitura e escrita dos arquivos. As chamadas de outros métodos foram consideradas operações individuais.

## 11.1 Código Original

### Método consultarQuantidade()

Quantidade de nós: 12

Quantidade de arestas: 15

Componentes conectados: 1

Cálculo:

V(G) = E - N + 2P

V(G) = 15 - 12 + 2 × 1

V(G) = 3 + 2

**V(G) = 5**

O método possui cinco caminhos básicos independentes, considerando o grafo elaborado.

### Método registrarSaida()

Quantidade de nós: 10

Quantidade de arestas: 12

Componentes conectados: 1

Cálculo:

V(G) = E - N + 2P

V(G) = 12 - 10 + 2 × 1

V(G) = 2 + 2

**V(G) = 4**

O método possui quatro caminhos básicos independentes, considerando o grafo elaborado.

### Método getUltimaMovimentacao()

O método possui apenas o retorno do atributo ultimaMovimentacao, sem estruturas de decisão.

Quantidade de nós: 3

Quantidade de arestas: 2

Componentes conectados: 1

V(G) = 2 - 3 + 2 × 1

**V(G) = 1**

### Soma das complexidades do código original

V(G) = 5 + 4 + 1

**Soma = 10**

---

## 11.2 Código Revisado

Para a versão revisada, foi utilizada a contagem de decisões e caminhos alternativos de exceção.

V(G) = D + 1

Onde D representa a quantidade de decisões e alternativas consideradas.

As condições compostas com o operador OU foram contabilizadas individualmente, considerando a avaliação de curto-circuito.

### Método validarCodigo()

O método possui cinco condições de validação:

- código nulo;
- código vazio ou em branco;
- código contendo vírgula;
- código contendo quebra de linha;
- código contendo retorno de carro.

V(G) = 5 + 1

**V(G) = 6**

### Método carregarEstoque()

Foram considerados:

- uma estrutura de repetição while;
- três estruturas de decisão if;
- um caminho de exceção na conversão da quantidade;
- um caminho de exceção na abertura do arquivo;
- um caminho de exceção durante a leitura.

V(G) = 7 + 1

**V(G) = 8**

### Método consultarQuantidade()

Foram consideradas:

- uma estrutura de repetição for;
- uma estrutura de decisão if.

V(G) = 2 + 1

**V(G) = 3**

### Método salvarEstoque()

Foram considerados:

- uma estrutura de repetição for;
- um caminho de exceção na abertura do arquivo;
- um caminho de exceção durante a escrita.

V(G) = 3 + 1

**V(G) = 4**

### Método registrarSaida()

Foram considerados:

- três estruturas de decisão if;
- uma estrutura de repetição for;
- um caminho de exceção na abertura do arquivo de movimentações;
- um caminho de exceção durante a escrita.

V(G) = 6 + 1

**V(G) = 7**

### Método getUltimaMovimentacao()

O método não possui estruturas de decisão.

V(G) = 0 + 1

**V(G) = 1**

### Soma das complexidades do código revisado

V(G) = 6 + 8 + 3 + 4 + 7 + 1

**Soma estimada = 29**

Os valores do código revisado foram obtidos por contagem estrutural, sem a construção de novos grafos completos.

Não foram expandidas todas as exceções implícitas do Java, as chamadas de outros métodos ou as possíveis falhas durante o fechamento automático dos arquivos.

---

## 11.3 Comparação da Complexidade Ciclomática

| **Método** | **Original** | **Revisado** |
| ---------- | ------------ | ------------ |
| validarCodigo() | — | 6 |
| carregarEstoque() | — | 8 |
| consultarQuantidade() | 5 | 3 |
| salvarEstoque() | — | 4 |
| registrarSaida() | 4 | 7 |
| getUltimaMovimentacao() | 1 | 1 |
| **Soma das complexidades** | **10** | **29** |

O aumento da soma das complexidades ocorreu devido à implementação de novas validações, tratamento de exceções e funcionalidades que não estavam presentes no código original.

Apesar do aumento, a divisão das responsabilidades em métodos específicos contribuiu para melhorar a organização e a manutenção do código.

A soma das complexidades individuais não representa a complexidade de um único grafo.

---

# 12. Caminhos Básicos Independentes

Os caminhos básicos independentes foram identificados a partir dos grafos de fluxo de controle do código original.

## 12.1 Método consultarQuantidade()

| **Caminho** | **Sequência de nós** | **Descrição** |
| ----------- | -------------------- | ------------- |
| C1 | 1 → 2 → 3 → 4 → 5 → 11 → 12 | Arquivo vazio |
| C2 | 1 → 2 → 3 → 4 → 5 → 6 → 7 → 5 → 11 → 12 | Produto não encontrado em arquivo com uma linha |
| C3 | 1 → 2 → 3 → 4 → 5 → 6 → 7 → 8 → 9 → 11 → 12 | Produto encontrado na primeira linha |
| C4 | 1 → 2 → 3 → 10 → 11 → 12 | Falha na abertura do arquivo |
| C5 | 1 → 2 → 3 → 4 → 5 → 10 → 11 → 12 | Falha durante a leitura |

## 12.2 Método registrarSaida()

| **Caminho** | **Sequência de nós** | **Descrição** |
| ----------- | -------------------- | ------------- |
| C6 | 1 → 2 → 3 → 9 → 10 | Quantidade superior ao estoque |
| C7 | 1 → 2 → 3 → 4 → 5 → 6 → 7 → 10 | Saída aceita pelo código original |
| C8 | 1 → 2 → 3 → 4 → 8 → 9 → 10 | Falha na abertura do arquivo de movimentações |
| C9 | 1 → 2 → 3 → 4 → 5 → 8 → 9 → 10 | Falha durante a escrita |

Foram identificados nove caminhos básicos independentes nos dois métodos principais.

Os caminhos serviram como referência para a elaboração dos casos de teste.

---

# 13. Planejamento e Matriz de Casos de Teste

Foram planejados 22 casos de teste, sendo 20 casos iniciais e dois casos complementares.

Os testes foram elaborados considerando:

- caminhos básicos independentes;
- entradas válidas e inválidas;
- valores limites;
- situações de exceção;
- atualização do estoque;
- gravação das movimentações;
- comportamento dos métodos.

## 13.1 Dados Utilizados

O arquivo estoque.csv foi preparado com os seguintes dados fictícios:

```csv
P001,10
P002,5
P003,0
```

Os dados foram restaurados antes dos testes que modificavam o estoque, permitindo a comparação entre as versões.

## 13.2 Matriz de Casos de Teste

| **ID** | **Caminho de referência** | **Cenário** | **Esperado** | **Original** | **Revisado** |
| ------ | ------------------------- | ----------- | ------------ | ------------ | ------------ |
| CT01 | C1 | Arquivo vazio | 0 | 0 | 0 |
| CT02 | C2 | Produto inexistente | 0 | 0 | 0 |
| CT03 | C3 | Produto existente | 10 | 10 | 10 |
| CT04 | C4 | Arquivo inexistente | IOException | 0 | FileNotFoundException |
| CT05 | C5 | Falha durante a leitura | IOException | Não executado | Não executado |
| CT06 | C2/C3 | Consulta de estoque zerado | 0 | 0 | 0 |
| CT07 | C2 | Código vazio | IllegalArgumentException | 0 | IllegalArgumentException |
| CT08 | C2 | Código nulo | IllegalArgumentException | 0 | IllegalArgumentException |
| CT09 | C3 parcial | Quantidade inválida no CSV | IOException | NumberFormatException | IOException |
| CT10 | C3 parcial | Linha incompleta | IOException | ArrayIndexOutOfBoundsException | IOException |
| CT11 | C6 | Saída superior ao estoque | false | false | false |
| CT12 | C7 | Saída válida | true | true | true |
| CT13 | C8 | Falha na abertura da movimentação | Falha com motivo comunicado | false | FileNotFoundException |
| CT14 | C9 | Falha durante a escrita | IOException | Não executado | Não executado |
| CT15 | C7 | Saída igual ao estoque | true | true | true |
| CT16 | C7 | Saída com quantidade zero | false | true | false |
| CT17 | C7 | Saída com quantidade negativa | false | true | false |
| CT18 | C6 | Saída de produto sem estoque | false | false | false |
| CT19 | C6 | Saída de produto inexistente | false | false | false |
| CT20 | C7 | Atualização do estoque | 7 | 10 | 7 |
| CT21 | C7 | Registro da movimentação | P001,3 | Arquivo vazio | P001,3 |
| CT22 | C7 + getter | Última movimentação | P001 | P001 | P001 |

Os caminhos apresentados são referências aos grafos do código original. Alguns testes percorrem repetições adicionais ou são interrompidos por exceções não representadas nos caminhos básicos.

No CT06, o método percorre registros que não correspondem ao código solicitado antes de encontrar o produto desejado.

A exceção FileNotFoundException é uma subclasse de IOException, sendo considerada válida nos respectivos casos.

No CT13, o código original retornou false, indicando uma falha, mas não apresentou o motivo. Por isso, o resultado foi considerado reprovado no critério de tratamento de erros.

No CT21, o arquivo estava vazio no momento da leitura realizada pelo teste original.

## 13.3 Classificação dos Resultados

| **ID** | **Código Original** | **Código Revisado** |
| ------ | ------------------- | ------------------- |
| CT01 | Aprovado | Aprovado |
| CT02 | Aprovado | Aprovado |
| CT03 | Aprovado | Aprovado |
| CT04 | Reprovado | Aprovado |
| CT05 | Não executado | Não executado |
| CT06 | Aprovado | Aprovado |
| CT07 | Reprovado | Aprovado |
| CT08 | Reprovado | Aprovado |
| CT09 | Reprovado | Aprovado |
| CT10 | Reprovado | Aprovado |
| CT11 | Aprovado | Aprovado |
| CT12 | Aprovado | Aprovado |
| CT13 | Reprovado | Aprovado |
| CT14 | Não executado | Não executado |
| CT15 | Aprovado | Aprovado |
| CT16 | Reprovado | Aprovado |
| CT17 | Reprovado | Aprovado |
| CT18 | Aprovado | Aprovado |
| CT19 | Aprovado | Aprovado |
| CT20 | Reprovado | Aprovado |
| CT21 | Reprovado | Aprovado |
| CT22 | Aprovado | Aprovado |

A matriz detalhada encontra-se na planilha PLANO DE TESTE.xlsx.

---

# 14. Refatoração

O código original foi preservado na pasta original, enquanto as melhorias foram implementadas em uma nova versão, armazenada na pasta revisado.

## 14.1 Melhorias Implementadas

- utilização de try-with-resources para fechamento dos arquivos;
- validação dos códigos dos produtos;
- bloqueio de quantidades negativas ou iguais a zero;
- validação da estrutura do arquivo CSV;
- tratamento de quantidades inválidas no arquivo;
- identificação de códigos duplicados;
- atualização do estoque após o registro de uma saída;
- tratamento e propagação de exceções;
- divisão das responsabilidades em métodos específicos;
- inclusão de comentários para facilitar a compreensão.

## 14.2 Comparação entre as Versões

| **Critério** | **Código Original** | **Código Revisado** |
| ------------ | ------------------- | ------------------- |
| Segurança | Aceita entradas inválidas | Valida códigos e quantidades |
| Confiabilidade | Não atualiza o estoque | Atualiza o estoque nas saídas bem-sucedidas |
| Legibilidade | Responsabilidades concentradas | Métodos com responsabilidades específicas |
| Tratamento de erros | Ignora exceções | Comunica as exceções |
| Gerenciamento de recursos | Não fecha os arquivos adequadamente | Utiliza try-with-resources |
| Integridade dos dados | Não valida os registros do CSV | Realiza validações dos registros |
| Movimentações | Falha de gravação observada | Gravação confirmada no teste |

---

# 15. Instruções de Execução

## 15.1 Pré-requisitos

- Java JDK instalado;
- terminal disponível;
- arquivos organizados conforme a estrutura do projeto.

Os testes foram desenvolvidos utilizando Java, sem frameworks externos.

As classes de teste apresentam os resultados esperados e observados no terminal, permitindo a comparação manual dos resultados.

## 15.2 Execução do Código Original

A partir da pasta principal do projeto, acessar a pasta original:

```powershell
cd original
```

Compilar os arquivos:

```powershell
javac -encoding UTF-8 -d . EstoqueArquivo.java ../testes/TesteEstoque.java ../testes/TesteExcecoes.java
```

Executar os testes funcionais:

```powershell
java -cp . TesteEstoque
```

Executar os testes de exceções:

```powershell
java -cp . TesteExcecoes
```

## 15.3 Execução do Código Revisado

A partir da pasta original, acessar a pasta revisado:

```powershell
cd ..
cd revisado
```

Compilar os arquivos:

```powershell
javac -encoding UTF-8 -d . EstoqueArquivo.java ../testes/TesteEstoque.java ../testes/TesteExcecoes.java
```

Executar os testes funcionais:

```powershell
java -cp . TesteEstoque
```

Executar os testes de exceções:

```powershell
java -cp . TesteExcecoes
```

Os testes devem ser realizados exclusivamente com os arquivos fictícios do projeto, pois modificam os arquivos de estoque e movimentações durante sua execução.

---

# 16. Resultados Obtidos

| **Indicador** | **Código Original** | **Código Revisado** |
| ------------- | ------------------- | ------------------- |
| Casos planejados | 22 | 22 |
| Casos executados | 20 | 20 |
| Casos aprovados | 10 | 20 |
| Casos reprovados | 10 | 0 |
| Casos não executados | 2 | 2 |
| Taxa de aprovação dos executados | 50% | 100% |

## 16.1 Taxa de Aprovação do Código Original

Taxa de aprovação = (Testes aprovados / Testes executados) × 100

Taxa de aprovação = (10 / 20) × 100

**Taxa de aprovação = 50%**

## 16.2 Taxa de Aprovação do Código Revisado

Taxa de aprovação = (20 / 20) × 100

**Taxa de aprovação = 100%**

A versão revisada apresentou uma melhoria de 50 pontos percentuais na taxa de aprovação dos testes executados.

Os resultados demonstram melhorias na validação das entradas, tratamento de exceções, atualização do estoque e gravação das movimentações.

A taxa de aprovação não representa uma medição de cobertura estrutural completa do código.

---

# 17. Evidências

## 17.1 Testes do Código Original

![Testes do código original](./evidencias/testes_original.png)

## 17.2 Testes do Código Revisado

![Testes do código revisado](./evidencias/testes_revisado.png)

## 17.3 Falha no Gerenciamento de Arquivos

Durante a execução inicial dos testes, ocorreu uma falha ao tentar excluir o arquivo estoque.csv.

O comportamento observado é compatível com a ausência de fechamento do BufferedReader no código original, embora a causa não tenha sido isolada experimentalmente.

A ordem de execução dos testes foi reorganizada para permitir a realização dos demais casos sem alterar o código original.

![Falha no gerenciamento de arquivos](./evidencias/erro_fechamento_arquivo_original.png)

## 17.4 Testes de Exceções do Código Original

![Testes de exceções do original](./evidencias/testes_excecoes_original.png)

## 17.5 Testes de Exceções do Código Revisado

![Testes de exceções do revisado](./evidencias/testes_excecoes_revisado.png)

## 17.6 Testes Complementares do Código Original

![Testes complementares do original](./evidencias/testes_complementares_original_1.png)
![Testes complementares do original](./evidencias/testes_complementares_original_2.png)

## 17.7 Testes Complementares do Código Revisado

![Testes complementares do revisado](./evidencias/testes_complementares_revisado_1.png)
![Testes complementares do revisado](./evidencias/testes_complementares_revisado_2.png)

---

# 18. Limitações

## 18.1 Casos de Teste Não Executados

### CT05 — Falha durante a leitura

O teste não foi executado devido à dificuldade de simular uma IOException durante a leitura, após a abertura bem-sucedida do arquivo.

Uma possível solução seria utilizar um objeto de teste que simulasse uma falha durante a operação de leitura.

### CT14 — Falha durante a escrita

O teste não foi executado devido à dificuldade de simular uma IOException durante a gravação, após a abertura bem-sucedida do arquivo.

Uma possível solução seria utilizar um objeto de teste que simulasse uma falha durante a operação de escrita.

A implementação dessas estratégias exigiria alterações adicionais na estrutura do código, permitindo a substituição dos objetos responsáveis pela leitura e escrita.

Os dois casos foram registrados como não executados, sem atribuição de resultados não comprovados.

## 18.2 Limitações do Código Revisado

Apesar das melhorias implementadas, foram identificadas possibilidades de evolução:

- diferenciar produtos inexistentes de produtos com estoque zerado;
- garantir a consistência do estoque caso ocorra uma falha no registro da movimentação;
- implementar uma estratégia de gravação mais segura do arquivo CSV;
- controlar acessos simultâneos aos arquivos;
- facilitar a simulação de exceções;
- ampliar os testes das novas validações.

A aprovação de todos os casos executados não garante a ausência de outros defeitos.

---

# 19. Justificativa

Inicialmente, realizei uma análise estática do código original, buscando identificar problemas relacionados à lógica de programação, validação de entradas, tratamento de exceções, gerenciamento de arquivos e integridade dos dados. Essa análise permitiu identificar possíveis falhas antes mesmo da execução do programa.

Em seguida, construí os grafos de fluxo de controle dos métodos consultarQuantidade() e registrarSaida(). A partir desses grafos, calculei a complexidade ciclomática e identifiquei os caminhos básicos independentes, utilizando essas informações como base para o planejamento dos casos de teste.

Optei por desenvolver os testes utilizando a própria linguagem Java, sem frameworks externos, por considerar essa abordagem suficiente para o contexto da atividade. Foram criadas duas classes de teste, uma destinada à verificação dos comportamentos funcionais e outra ao tratamento de exceções.

Para garantir condições semelhantes de execução, utilizei arquivos CSV com dados fictícios e preparei novamente o estoque antes dos testes. Os resultados esperados foram definidos previamente e comparados com os resultados apresentados no terminal, permitindo identificar divergências entre o comportamento esperado e o comportamento real do sistema.

Após a identificação dos problemas, desenvolvi uma versão revisada com auxílio de inteligência artificial, mantendo o código original preservado. Executei os mesmos casos de teste nas duas versões para verificar se as alterações realizadas corrigiram as falhas identificadas sem comprometer os comportamentos que já funcionavam corretamente.

Durante o desenvolvimento, também acrescentei dois testes complementares para verificar a gravação efetiva das movimentações e a atualização do atributo responsável pela última movimentação, pois apenas verificar o retorno dos métodos não seria suficiente para comprovar essas funcionalidades.

Dos 22 casos planejados, 20 foram executados em cada versão. Dois casos não foram executados devido à dificuldade de simular falhas específicas durante a leitura e a escrita dos arquivos. Essa limitação foi registrada na documentação para garantir a transparência dos resultados.

O código original apresentou 10 testes aprovados e 10 reprovados, enquanto o código revisado apresentou 20 testes aprovados e nenhum reprovado. Dessa forma, a taxa de aprovação dos testes executados passou de 50% para 100%, considerando os critérios efetivamente verificados.

Em relação à complexidade ciclomática, a soma dos valores calculados passou de 10 no código original para uma estimativa de 29 no código revisado. O aumento ocorreu devido à implementação de novas validações, tratamento de erros e funcionalidades. Apesar disso, a separação das responsabilidades em métodos específicos contribuiu para melhorar a organização e a manutenção do código.

Durante a atividade, utilizei a inteligência artificial como ferramenta de apoio para compreender os conceitos de teste de caixa branca, estruturar os casos de teste, gerar e revisar códigos, auxiliar nos cálculos da complexidade ciclomática, interpretar os resultados e organizar a documentação. As execuções foram realizadas no meu ambiente de desenvolvimento, e os resultados foram registrados por meio de evidências reais obtidas no terminal.

Apesar das melhorias implementadas, reconheço que ainda existem limitações, como a dificuldade de simular determinadas exceções e a necessidade de garantir a consistência do estoque caso ocorra uma falha durante o registro da movimentação.

A metodologia adotada possibilitou comparar as duas versões de maneira organizada e repetível, demonstrando melhorias na confiabilidade, na validação dos dados e no tratamento de erros, sem desconsiderar as limitações ainda existentes no sistema.

---

# 20. Conclusão

A realização deste projeto permitiu aplicar na prática os conceitos de análise estática, teste de caixa branca, complexidade ciclomática e refatoração de código.

A análise do código original possibilitou identificar problemas que comprometiam a qualidade e a confiabilidade do sistema de controle de estoque.

Após a implementação das melhorias, a versão revisada apresentou aprovação em todos os 20 casos de teste executados, demonstrando uma evolução em relação ao código original.

Com a realização da atividade, pude compreender que a qualidade de um software não depende apenas do seu funcionamento, mas também da capacidade de validar informações, tratar situações inesperadas e manter a consistência dos dados.

Concluo que os testes de caixa branca e a revisão de código são ferramentas importantes para identificar falhas internas, orientar melhorias e aumentar a confiabilidade de um sistema.

---

# 21. Referências

- Material de aula disponibilizado pelo professor sobre Testes de Caixa Branca.
- Documentação oficial Java: https://docs.oracle.com/en/java/
- Documentação oficial Git: https://git-scm.com/doc
- Documentação oficial GitHub: https://docs.github.com/
