# Controle de Equipamentos e Chaves API

API REST desenvolvida para o gerenciamento de inventário e controle de empréstimos de equipamentos de tecnologia e chaves de acesso.

## Tecnologias Utilizadas
* Java 21
* Spring Boot 3.4.5
* PostgreSQL
* Spring Data JPA
* Hibernate
* Swagger/OpenAPI 3.0
* Maven

## Funcionalidades e Regras de Negocio
* CRUD de Equipamentos: Operações de listagem, busca por ID, cadastro, atualização e deleção.
* Regra de Empréstimo: Endpoint via PATCH que valida o status do equipamento e impede empréstimos em duplicidade (Retorno HTTP 409 Conflict).
* Tratamento de Erros: Validação de presença de dados no banco com respostas customizadas (Retorno HTTP 404 Not Found).
* Documentação: Interface interativa para testes de endpoints via Swagger UI.

## Configuração do Ambiente

### 1. Requisitos
* Java 21 ou superior instalado.
* PostgreSQL instalado e em execução.
* Criar um banco de dados chamado: controle_equipamentos

### 2. Variáveis de Conexão
As credenciais de acesso ao banco de dados estão configuradas no arquivo src/main/resources/application.properties. Caso seu ambiente local utilize credenciais diferentes, ajuste os valores abaixo:

* SPRING_DATASOURCE_URL: jdbc:postgresql://localhost:5432/controle_equipamentos
* SPRING_DATASOURCE_USERNAME: postgres
* SPRING_DATASOURCE_PASSWORD: sua_senha_local

### 3. Execução
Para executar a aplicação localmente, utilize os comandos abaixo no terminal:

```bash
git clone https://github.com/guilherme-rosa/controle-de-equipamentos-api.git
cd controle-de-equipamentos-api
./mvnw spring-boot:run
```
4. Documentação da API

Após a inicialização, a documentação OpenAPI e a interface de testes (Swagger) estarão disponíveis no endereço:

http://localhost:8080/swagger-ui.html