# 🎉 EventClear API

**EventClear** é uma API RESTful desenvolvida com Java 17 e Spring Boot 3, projetada para gerenciar o cadastro e a consulta de eventos. A aplicação foi construída seguindo os princípios da **Arquitetura Limpa (Clean Architecture)** para garantir um código desacoplado, testável e de fácil manutenção.

---

## 📖 Índice

- [Sobre o Projeto](#-sobre-o-projeto)
- [Arquitetura](#-arquitetura)
- [Tecnologias Utilizadas](#️-tecnologias-utilizadas)
- [Como Executar](#-como-executar)
- [Endpoints da API](#-endpoints-da-api)
- [Próximos Passos](#-próximos-passos)
- [Licença](#-licença)

---

## 🌟 Sobre o Projeto

O objetivo do **EventClear** é fornecer uma solução robusta e bem estruturada para o gerenciamento de eventos. A escolha pela Arquitetura Limpa permite uma clara separação de responsabilidades:

- **Independência de Frameworks:** O núcleo de regras de negócio não depende de detalhes externos como o Spring Boot.
- **Testabilidade:** As regras de negócio podem ser testadas sem a necessidade de um banco de dados ou um servidor web.
- **Manutenibilidade:** A troca de componentes externos (como o banco de dados) tem impacto mínimo no restante da aplicação.

---

## 🧱 Arquitetura

O projeto é dividido em camadas, conforme os princípios da Arquitetura Limpa:
```text
src
├── core
│   ├── entities         → Objetos de domínio puros, sem dependências externas (Ex: Evento).
│   └── usecases         → Orquestram as regras de negócio da aplicação (Ex: CriarEventoUseCase).
│
├── infrastructure
│   ├── dtos             → Data Transfer Objects, para transferência de dados com o mundo externo.
│   ├── mapper           → Conversores entre DTOs e Entidades de domínio.
│   ├── persistence      → Implementações concretas de repositórios e acesso a dados (JPA/Hibernate).
│   └── presentation     → Controladores REST que expõem a API para o cliente.
│
└── EventCleanApplication.java
```


O fluxo de uma requisição segue de fora para dentro: `Controller` -> `UseCase` -> `Entity`.

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java 17
- **Framework:** Spring Boot 3.x
- **Persistência:** Spring Data JPA / Hibernate
- **Banco de Dados:** H2 Database (em memória, para desenvolvimento)
- **Build:** Apache Maven
- **Utilitários:** Lombok (para redução de código boilerplate)

---

## 🚀 Como Executar

### Pré-requisitos

- JDK 17 ou superior
- Apache Maven 3.8 ou superior

### Passos

1.  **Clone o repositório:**
    ```bash
    git clone [https://github.com/seu-usuario/EventClear.git](https://github.com/seu-usuario/EventClear.git)
    ```

2.  **Navegue até o diretório do projeto:**
    ```bash
    cd EventClear
    ```

3.  **Compile e execute a aplicação com o Maven:**
    ```bash
    mvn spring-boot:run
    ```

4.  A aplicação estará disponível em `http://localhost:8080`.

---

## 📦 Endpoints da API

A URL base para todos os endpoints é: `http://localhost:8080/api/v1`

### 1. Criar um Novo Evento

Cria e persiste um novo evento no banco de dados.

- **Método:** `POST`
- **Endpoint:** `/eventos`

**Corpo da Requisição (Request Body):**

```json
{
  "nome": "Festival de Música Independente 2025",
  "descricao": "Evento com diversas bandas e artistas independentes.",
  "dataInicio": "2025-09-20T15:00:00",
  "dataFim": "2025-09-20T23:59:00",
  "localEvento": "Parque Ibirapuera - São Paulo",
  "capacidade": 3000,
  "organizador": "Cultura Livre Produções",
  "tipo": "MUSICA"
}
Resposta de Sucesso (Status 201 Created):

Retorna o evento recém-criado, incluindo o id gerado pelo sistema.

JSON

{
  "id": "c1f7a3d0-5b6d-4e8f-8c9a-1b2c3d4e5f6a",
  "nome": "Festival de Música Independente 2025",
  "descricao": "Evento com diversas bandas e artistas independentes.",
  "dataInicio": "2025-09-20T15:00:00",
  "dataFim": "2025-09-20T23:59:00",
  "localEvento": "Parque Ibirapuera - São Paulo",
  "capacidade": 3000,
  "organizador": "Cultura Livre Produções",
  "tipo": "MUSICA"
}
2. Listar Todos os Eventos
Retorna uma lista com todos os eventos cadastrados.

Método: GET

Endpoint: /eventos

Resposta de Sucesso (Status 200 OK):

JSON

[
  {
    "id": "c1f7a3d0-5b6d-4e8f-8c9a-1b2c3d4e5f6a",
    "nome": "Festival de Música Independente 2025",
    "localEvento": "Parque Ibirapuera - São Paulo",
    "dataInicio": "2025-09-20T15:00:00"
  },
  {
    "id": "e4b2a1c9-8d7e-6f5g-4h3i-2j1k0l9m8n7p",
    "nome": "Feira de Tecnologia e Inovação",
    "localEvento": "Expo Center Norte - São Paulo",
    "dataInicio": "2025-10-15T09:00:00"
  }
]
(Nota: a resposta pode conter mais ou menos campos, dependendo do DTO de listagem)

3. Buscar Evento por ID
Busca um evento específico pelo seu identificador único.

Método: GET

Endpoint: /eventos/{id}

Exemplo de Uso:
GET http://localhost:8080/api/v1/eventos/c1f7a3d0-5b6d-4e8f-8c9a-1b2c3d4e5f6a

Resposta de Sucesso (Status 200 OK):

JSON

{
  "id": "c1f7a3d0-5b6d-4e8f-8c9a-1b2c3d4e5f6a",
  "nome": "Festival de Música Independente 2025",
  "descricao": "Evento com diversas bandas e artistas independentes.",
  "dataInicio": "2025-09-20T15:00:00",
  "dataFim": "2025-09-20T23:59:00",
  "localEvento": "Parque Ibirapuera - São Paulo",
  "capacidade": 3000,
  "organizador": "Cultura Livre Produções",
  "tipo": "MUSICA"
}
✅ Próximos Passos
[ ] Implementar autenticação e autorização com Spring Security e JWT.
[ ] Adicionar validações nos DTOs de entrada (@Valid).
[ ] Criar um tratamento de exceções global (@ControllerAdvice).
[ ] Implementar paginação e ordenação nos endpoints de listagem.
[ ] Adicionar testes unitários (JUnit/Mockito) para os casos de uso.
[ ] Adicionar testes de integração para os controladores.
[ ] Gerar documentação da API com Springdoc (Swagger/OpenAPI).
[ ] Containerizar a aplicação com Docker.
