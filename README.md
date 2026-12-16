# Spring App Review

API REST didática desenvolvida com Java 17 e Spring Boot 3.4.2 para praticar conceitos fundamentais de desenvolvimento web, validação de entradas, documentação OpenAPI e monitoramento com Spring Boot Actuator.

A aplicação demonstra operações de saudação. **Não implementa cadastro, consulta ou persistência de usuários.**

## Funcionalidades

- Endpoint GET que retorna uma saudação fixa.
- Endpoint POST que recebe nome e e-mail, valida os campos e retorna uma saudação com o nome informado.
- Validação de entrada com Bean Validation.
- Tratamento centralizado de erros.
- Documentação interativa com Swagger/OpenAPI.
- Endpoint de saúde com Spring Boot Actuator.

## Tecnologias

- Java 17 (versão definida para compilação).
- Spring Boot 3.4.2.
- Spring Web.
- Spring Validation.
- Spring Boot Actuator.
- Springdoc OpenAPI.
- Lombok.
- Maven.

## Requisitos

- JDK 17 ou superior.
- Maven (ou Maven Wrapper incluído no repositório).
- Docker (opcional).

## Estrutura e arquitetura

O código-fonte está organizado por responsabilidade:

| Pacote / diretório | Responsabilidade |
| --- | --- |
| `controller` | Recebe as requisições HTTP e encaminha as operações para o serviço. |
| `service` | Implementa a lógica usada para montar as mensagens de saudação. |
| `dto` | Define o formato dos dados recebidos e suas regras de validação. |
| `domain` | Contém a classe de domínio `User`; não representa persistência ou cadastro implementado. |
| `infra` | Centraliza o tratamento das exceções e a construção das respostas de erro. |
| `src/main/resources` | Mantém as configurações da aplicação. |
| `src/test` | Contém os testes automatizados. |

O fluxo principal de uma requisição POST é: Controller → DTO/validação → Service → resposta HTTP. Exceções tratadas pela aplicação são encaminhadas ao componente de infraestrutura.

## Executando o projeto

Clone o repositório:

```bash
git clone https://github.com/bispobr/spring-app-review.git
cd spring-app-review
```

Execute com o Maven Wrapper:

```bash
sh ./mvnw spring-boot:run
```

No Windows, utilize:

```bat
mvnw.cmd spring-boot:run
```

Também é possível utilizar uma instalação local do Maven com `mvn spring-boot:run`.

A API estará disponível em `http://localhost:8080`.

> **Nota sobre o Maven Wrapper:** o script `mvnw` está versionado sem permissão de execução. Por isso, em ambientes Linux/macOS, utilize `sh ./mvnw` em vez de `./mvnw`.

## Contrato da API

| Método | Endpoint | Descrição | Respostas principais |
| --- | --- | --- | --- |
| GET | `/hello-word` | Retorna uma saudação fixa. | `200 OK`; `500 Internal Server Error` em erro inesperado. |
| POST | `/hello-word` | Valida nome e e-mail e retorna uma saudação com o nome informado. | `200 OK`, `400 Bad Request` ou `500 Internal Server Error`. |
| GET | `/actuator/health` | Informa o estado de saúde disponibilizado pelo Actuator. | `200 OK` quando consultado com sucesso. |

### GET /hello-word

Retorna uma saudação fixa:

```bash
curl http://localhost:8080/hello-word
```

Resposta HTTP 200:

```text
Hello! Usuario
```

### POST /hello-word

Recebe um nome e um e-mail. Ambos são obrigatórios; o nome não pode estar em branco e o e-mail deve possuir formato válido.

```bash
curl -X POST http://localhost:8080/hello-word \
  -H "Content-Type: application/json" \
  -d '{"nome":"Ana","email":"ana@example.com"}'
```

Resposta HTTP 200:

```text
Hello! Ana
```

O campo `email` existe para demonstrar validação de entrada. Ele não é utilizado na mensagem de saudação, não é armazenado e não existe persistência de usuários nesta aplicação.

Entradas que não atendam às validações retornam HTTP 400, com informações sobre os campos inválidos. Corpos JSON malformados também retornam HTTP 400. Rotas não encontradas retornam HTTP 404. Erros inesperados são tratados com HTTP 500 e uma mensagem genérica.

## Swagger / OpenAPI

Com a aplicação em execução, acesse a documentação interativa:

```text
http://localhost:8080/swagger-ui/index.html
```

## Actuator

O endpoint de saúde disponibilizado pela configuração do projeto é:

```text
http://localhost:8080/actuator/health
```

A configuração expõe somente o endpoint `health` pela interface web do Actuator e não exibe detalhes internos de saúde na resposta.

## Docker

Gere o pacote da aplicação:

```bash
sh ./mvnw clean package
```

Gere a imagem:

```bash
docker build -t spring-app-review .
```

Execute o container:

```bash
docker run --rm -p 8080:8080 spring-app-review
```

O projeto é compilado com Java 17 e a imagem Docker utiliza OpenJDK 21 para executar o JAR.

## Testes

Execute os testes automatizados:

```bash
sh ./mvnw test
```

Para executar as verificações do ciclo Maven até a fase de verificação:

```bash
sh ./mvnw clean verify
```

## Configurações e limitações

- **Sem persistência:** não há banco de dados, repositório de dados ou operações de CRUD implementadas.
- **Sem autenticação/autorização:** o projeto não configura mecanismos de autenticação ou controle de acesso aos endpoints.
- **E-mail demonstrativo:** o e-mail recebido no POST é validado, mas não é utilizado na resposta nem armazenado.
- **Actuator restrito:** somente o endpoint de saúde é exposto pela interface web; detalhes internos não são retornados.
- **Sem dependências externas de execução:** a aplicação não exige banco de dados ou integração com serviços externos para executar suas operações de saudação.

## Objetivo didático

Este repositório é um exercício de revisão de conceitos do Spring Boot. Os endpoints demonstram requisições HTTP, validação de DTOs, respostas de saudação, tratamento de erros, documentação OpenAPI e monitoramento básico. Não representa um sistema de gerenciamento de usuários.
