# 🎉 EventClear

**EventClear** é uma API REST desenvolvida em Java 17 com Spring Boot, seguindo os princípios da **Arquitetura Limpa (Clean Architecture)**. O objetivo do projeto é permitir o cadastro, listagem e busca de eventos com organização clara de responsabilidades e separação de camadas.

---

## 🧱 Estrutura do Projeto

O projeto segue a arquitetura limpa, dividida nas seguintes camadas:

\`\`\`
src
├── core
│   ├── entities       → Entidades de domínio (ex: Evento)
│   └── usecases       → Casos de uso (regras de negócio)
├── infrastructure
│   ├── dtos           → Data Transfer Objects
│   ├── mapper         → Mapeadores entre DTO e Entidade
│   ├── persistence    → Repositórios e persistência (ex: JPA)
│   └── presentation   → Controllers REST
└── EventCleanApplication.java
\`\`\`

---

## 🛠️ Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.x**
- **Maven**
- **Lombok** (opcional)
- **JPA / Hibernate**
- **H2 Database** (para testes, pode ser trocado por PostgreSQL, MySQL, etc)

---

## 🚀 Como Executar

### Pré-requisitos

- Java 17+
- Maven 3.8+

### Passos

1. Clone o repositório:
   \`\`\`bash
   git clone https://github.com/seu-usuario/EventClear.git
   \`\`\`

2. Navegue até o diretório do projeto:
   \`\`\`bash
   cd EventClear
   \`\`\`

3. Compile e execute com Maven:
   \`\`\`bash
   mvn spring-boot:run
   \`\`\`

4. A API estará disponível em:
   \`\`\`
   http://localhost:8080/api/v1/
   \`\`\`

---

## 📦 Endpoints

### 1. Criar Evento

- **POST** \`/api/v1/criarevento\`

**Exemplo de corpo da requisição:**

\`\`\`json
{
  "nome": "Festival de Música Independente 22030",
  "descricao": "Evento com diversas bandas e artistas independentes apresentando seus trabalhos autorais.",
  "dataInicio": "2025-07-20T15:00:00",
  "dataFim": "2025-07-20T23:59:00",
  "localEvento": "Parque Ibirapuera - São Paulo",
  "capacidade": 3000,
  "organizador": "Cultura Livre Produções",
  "tipo": "MUSICA"
}
\`\`\`

**Resposta de sucesso:**

\`\`\`json
{
  "Mensagem: ": "Evento cadastrado com sucesso no banco de dados",
  "Dados do evento: ": {
    "id": 1,
    "nome": "Festival de Música Independente 22030",
    ...
  }
}
\`\`\`

---

### 2. Listar Todos os Eventos

- **GET** \`/api/v1/\`

Retorna uma lista de eventos.

---

### 3. Buscar Evento por Identificador

- **GET** \`/api/v1/identificador/{identificador}\`

Exemplo:
\`\`\`
GET /api/v1/identificador/evt123
\`\`\`

---

## 🧪 Testes

Você pode testar os endpoints usando ferramentas como:

- [Postman](https://www.postman.com/)
- [Insomnia](https://insomnia.rest/)
- \`curl\` no terminal

---

## 📁 Pacotes e Classes Relevantes

- **EventoController** – Controlador REST
- **CriarEventoUseCase**, **BuscarEventoUseCase**, **FiltrarIdentificadorEventoUsecase** – Casos de uso
- **EventoDtoMapper** – Mapeia entre DTO e Entidade
- **Evento** – Entidade de domínio
- **EventoDto** – Objeto de transferência

---

## ✅ Próximos Passos

- Adicionar autenticação e autorização (Spring Security)
- Implementar paginação e filtros avançados
- Adicionar testes unitários e de integração
- Documentação com Swagger/OpenAPI
