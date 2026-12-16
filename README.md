# Sistema de Empréstimo de Biblioteca — API

API REST em Java com Spring Boot para o controle de acervo e empréstimos de uma biblioteca: cadastro de livros, DTOs e validação por Strategy, documentada com Swagger.

## Tecnologias
- Java, Spring Boot
- DTO, padrão Strategy
- Swagger/OpenAPI

## Como rodar
Requer Java 17, Maven e um MySQL local. As credenciais do banco vêm de variáveis de ambiente, nunca do código:

```bash
export DB_USERNAME=root
export DB_PASSWORD=sua_senha_local
# opcional: export DB_URL=jdbc:mysql://localhost:3306/teste
cd biblioteca-api
mvn spring-boot:run
```

A documentação Swagger fica em `http://localhost:8080/swagger-ui.html`.

## Status
Projeto acadêmico (Ibmec).
