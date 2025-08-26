<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>
<body>
  <h1>Documentação do Projeto Tabela FIPE</h1>
  
  <h2>Descrição do Projeto</h2>
  <p>
      O projeto <strong>Tabela FIPE</strong> é uma aplicação Java desenvolvida com <strong>Spring Boot</strong> 
      (sem módulo web) que consome a <em>API da Tabela FIPE</em>. Ele permite buscar informações sobre veículos, 
      como <strong>marcas, modelos e anos</strong>, utilizando recursos modernos da linguagem como 
      <code>Streams</code> para filtrar os resultados. 
  </p>

  <h2>Estrutura do Projeto</h2>
  <pre>
/fipe
│
├── .idea/                       # Configurações do IntelliJ IDEA
├── .mvn/                        # Configurações do Maven Wrapper
├── src/                         # Código fonte da aplicação
│   └── main/
│       └── java/br/com/alura/fipe
│           ├── main              # Classes principais
│           │   ├── FipeApplication.java
│           │   └── Main.java
│           │
│           ├── models            # Modelos da aplicação
│           │   ├── Anos.java
│           │   ├── DadosVeiculo.java
│           │   ├── Modelos.java
│           │   └── Veiculo.java
│           │
│           └── service           # Serviços de consumo e conversão de dados
│               ├── ConsumoApi.java
│               ├── ConverteDados.java
│               └── IConverteDados.java
    </pre>

  <h2>Principais Classes</h2>
  <ul>
      <li><strong>FipeApplication</strong>: Classe principal que inicializa o projeto Spring Boot.</li>
      <li><strong>Main</strong>: Classe responsável por exibir o menu no console, interagir com o usuário e coordenar as chamadas para a API da Tabela FIPE.</li>
      <li><strong>ConsumoApi</strong>: Serviço responsável por realizar requisições HTTP para a API da FIPE.</li>
      <li><strong>ConverteDados</strong>: Classe responsável por converter os dados JSON retornados pela API em objetos Java.</li>
      <li><strong>IConverteDados</strong>: Interface que define os métodos de conversão de dados.</li>
      <li><strong>Veiculo</strong>: Record que representa uma marca da FIPE (código e nome).</li>
      <li><strong>Modelos</strong>: Record que representa modelos de uma marca específica.</li>
      <li><strong>Anos</strong>: Record que representa os anos de fabricação disponíveis para um modelo.</li>
      <li><strong>DadosVeiculo</strong>: Classe que contém os detalhes completos de um veículo (valor, marca, modelo, ano, etc.).</li>
  </ul>

  <h2>Funcionalidades</h2>
  <ul>
      <li><strong>Listagem de Marcas</strong>: O usuário pode listar as marcas de carros ou motos disponíveis na Tabela FIPE.</li>
      <li><strong>Busca de Modelos</strong>: A aplicação permite buscar modelos filtrando pelo nome digitado.</li>
      <li><strong>Busca por Ano</strong>: Após escolher a marca e o modelo, o usuário pode selecionar o ano de fabricação.</li>
      <li><strong>Detalhes do Veículo</strong>: Exibe informações detalhadas de um veículo, como valor e especificações.</li>
      <li><strong>Filtros com Streams</strong>: O código utiliza <code>Streams</code> para buscar marcas e modelos de forma eficiente.</li>
  </ul>

  <h2>Como Executar o Projeto</h2>
  <ol>
      <li><strong>Clone o repositório</strong>:
          <pre>
git clone https://github.com/seu_usuario/Tabela-Fipe-Java-com-Spring.git
cd Tabela-Fipe-Java-com-Spring
            </pre>
        </li>
        <li><strong>Compile e execute o projeto</strong>:
            <p>Utilize Maven para compilar:</p>
            <pre>
mvn clean install
mvn spring-boot:run
            </pre>
            <p>Ou execute diretamente pela sua IDE (IntelliJ IDEA, Eclipse, VS Code).</p>
        </li>
        <li><strong>Interaja pelo console</strong>:
            <p>A aplicação exibirá um menu no terminal para que você selecione:</p>
            <ul>
                <li>1 - Carros</li>
                <li>2 - Motos</li>
            </ul>
        </li>
    </ol>

  <h2>Contribuições</h2>
  <p>Contribuições são bem-vindas! Sinta-se à vontade para abrir <i>issues</i> ou enviar <i>pull requests</i>.</p>

  <h2>Observação</h2>
  <p>
      O projeto utiliza a API pública da Tabela FIPE, disponível em: 
      <a href="https://deividfortuna.github.io/fipe/" target="_blank">https://deividfortuna.github.io/fipe/</a>. 
      Certifique-se de estar conectado à internet ao executar as consultas.
  </p>
</body>
</html>
