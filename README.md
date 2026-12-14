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

- Java 17
- Spring Boot 3.4.2
- Spring Web
- Spring Validation
- Spring Boot Actuator
- Springdoc OpenAPI
- Lombok
- Maven

## Requisitos

- JDK 17 ou superior
- Maven (ou Maven Wrapper incluído no repositório)
- Docker (opcional)

## Executando o projeto

Clone o repositório:

```bash
git clone https://github.com/bispobr/spring-app-review.git
cd spring-app-review
```

Execute com Maven:

```bash
./mvnw spring-boot:run
```

No Windows, utilize `mvnw.cmd spring-boot:run`. Também é possível utilizar uma instalação local do Maven com `mvn spring-boot:run`.

A API estará disponível em `http://localhost:8080`.

## Endpoints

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

Entradas que não atendam às validações retornam HTTP 400. Corpos JSON malformados também retornam HTTP 400. Erros inesperados são tratados com HTTP 500 e uma mensagem genérica.

## Swagger / OpenAPI

Com a aplicação em execução, acesse a documentação interativa:

```text
http://localhost:8080/swagger-ui/index.html
```

## Actuator

O endpoint de saúde disponibilizado pela configuração padrão do projeto é:

```text
http://localhost:8080/actuator/health
```

Detalhes internos de saúde não são exibidos na resposta.

## Docker

Gere o pacote da aplicação:

```bash
./mvnw clean package
```

Gere a imagem:

```bash
docker build -t spring-app-review .
```

Execute o container:

```bash
docker run --rm -p 8080:8080 spring-app-review
```

## Testes

Execute os testes automatizados:

```bash
./mvnw test
```

## Objetivo didático

Este repositório é um exercício de revisão de conceitos do Spring Boot. Os endpoints demonstram requisições HTTP, validação de DTOs, respostas de saudação, tratamento de erros, documentação OpenAPI e monitoramento básico. Não representa um sistema de gerenciamento de usuários.
