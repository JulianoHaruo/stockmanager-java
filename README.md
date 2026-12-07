
# StockManager
![Java](https://img.shields.io/badge/Java-25-orange)
![Maven](https://img.shields.io/badge/Maven-Build-red)
![Status](https://img.shields.io/badge/Status-Concluido-green)

## Sobre o projeto

O StockManager é um sistema de gerenciamento de estoque
desenvolvido em Java, executado pelo terminal.

O projeto foi desenvolvido com o objetivo de aplicar
conhecimentos de programação orientada a objetos,
estruturas de dados, tratamento de exceções e organização
de código, simulando operações de controle de estoque.

## Funcionalidades

- Cadastro de produtos.
- Listagem de produtos.
- Busca de produtos por ID.
- Atualização de informações.
- Exclusão de produtos.
- Registro de entradas de estoque.
- Registro de saídas de estoque.
- Alertas de estoque baixo.
- Histórico de movimentações.
- Validação de dados e tratamento de exceções.

## Tecnologias utilizadas

- Java 25 (LTS)
- Apache Maven
- ArrayList
- Git
- GitHub
- IntelliJ IDEA

## Conceitos aplicados

- Programação orientada a objetos (POO).
- Encapsulamento.
- Classes e objetos.
- Estruturas de dados.
- Operações CRUD.
- Tratamento de exceções.
- Separação de responsabilidades.
- Validação de regras de negócio.
- Manipulação de datas e horários.

## Estrutura do projeto

    src/main/java/br/com/stockmanager/
    ├── Main.java
    ├── model/
    │   ├── Produto.java
    │   └── Movimentacao.java
    ├── service/
    │   └── ProdutoService.java
    └── view/
        └── Menu.java

## Como executar

### Pré-requisitos

- Java JDK 25
- Apache Maven

### Clonar o repositório

    git clone https://github.com/JulianoHaruo/stockmanager-java.git

### Acessar a pasta

    cd stockmanager-java

### Compilar o projeto

    mvn clean compile

### Executar a aplicação

    java -cp target/classes br.com.stockmanager.Main

Também é possível executar o projeto diretamente
pelo IntelliJ IDEA, através da classe Main.java.

## Regras de negócio

- Os produtos possuem identificadores únicos.
- O preço deve ser positivo.
- As quantidades não podem ser negativas.
- As movimentações devem possuir quantidade positiva.
- Não é permitido retirar mais unidades do que o
  estoque disponível.
- Produtos abaixo do estoque mínimo são sinalizados.
- As entradas e saídas são registradas no histórico.

## Limitações

Nesta versão, os dados são armazenados em memória
utilizando ArrayList. Portanto, as informações são
perdidas quando a aplicação é encerrada.

O histórico registra as operações de entrada e saída
de estoque, sem incluir o cadastro inicial e a
exclusão de produtos.

## Possíveis melhorias futuras

- Persistência de dados em arquivos.
- Implementação de testes automatizados.
- Desenvolvimento de uma interface gráfica.
- Integração com banco de dados.

## Autor

Juliano Haruo Gusikem Nucci Pereira

Estudante de Análise e Desenvolvimento de Sistemas
na FATEC Rubens Lara.

Projeto pessoal desenvolvido para fins de aprendizado
e composição de portfólio profissional.
