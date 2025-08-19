# Spring Drools App

Este projeto é uma aplicação simples em Java utilizando Spring Boot e Drools para aplicar regras de negócio. A aplicação expõe uma API HTTP que permite validar requisições com base em regras definidas em um arquivo `.drl`.

## Estrutura do Projeto

```
spring-drools-app
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com
│   │   │       └── example
│   │   │           └── droolsapp
│   │   │               ├── DroolsAppApplication.java
│   │   │               ├── controller
│   │   │               │   └── ValidationController.java
│   │   │               ├── service
│   │   │               │   └── DroolsService.java
│   │   │               └── model
│   │   │                   └── ValidationRequest.java
│   │   └── resources
│   │       ├── application.properties
│   │       └── rules
│   │           └── rules.drl
│   └── test
│       └── java
│           └── com
│               └── example
│                   └── droolsapp
│                       └── DroolsAppApplicationTests.java
├── pom.xml
└── README.md
```

## Requisitos

- Java 11 ou superior
- Maven

## Instalação

1. Clone o repositório:
   ```
   git clone <URL_DO_REPOSITORIO>
   ```
2. Navegue até o diretório do projeto:
   ```
   cd spring-drools-app
   ```
3. Compile o projeto usando Maven:
   ```
   mvn clean install
   ```

## Execução

Para executar a aplicação, utilize o seguinte comando:

```
mvn spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`.

## Uso da API

A API expõe um endpoint para validação:

### POST /validar

- **Descrição**: Recebe uma requisição de validação e aplica as regras de negócio definidas.
- **Corpo da Requisição**:
  ```json
  {
    "campo1": "valor1",
    "campo2": "valor2"
  }
  ```
- **Resposta**: Retorna o resultado da validação.

## Regras de Negócio

As regras de negócio estão definidas no arquivo `src/main/resources/rules/rules.drl`. Você pode modificar este arquivo para adicionar ou alterar as regras conforme necessário.

## Testes

Os testes automatizados estão localizados em `src/test/java/com/example/droolsapp/DroolsAppApplicationTests.java`. Para executar os testes, utilize o comando:

```
mvn test
```

## Contribuição

Sinta-se à vontade para contribuir com melhorias ou correções. Faça um fork do repositório e envie um pull request com suas alterações.# projeto-drolls-java
