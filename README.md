# EventClean

Projeto desenvolvido em **Java + Spring Boot**, estruturado em **Clean Architecture**, com foco em separação de responsabilidades, testabilidade e manutenção.  

A aplicação gerencia **Eventos**, permitindo criar, listar e buscar eventos por identificador de forma clara e escalável.

---

## 🧩 Arquitetura

O projeto segue os princípios da **Clean Architecture**:

- **Core** (Regras de negócio):
  - `entities`: Entidades do domínio puro (`Evento`).
  - `usecases`: Casos de uso que representam a lógica central (ex.: `CriarEventoUseCase`, `BuscarEventoUseCase`, `FiltrarIdentificadorEventoUsecase`).
  - `gateway`: Interface que define contrato de comunicação com o mundo externo (`EventoGateway`).

- **Infrastructure** (Implementações técnicas):
  - `persistence`: Entidades de banco de dados e repositórios (`EventoEntity`, `EventoRepository`).
  - `mapper`: Conversão entre entidades de domínio e DTOs (`EventoDtoMapper`).
  - `dtos`: Objetos de transferência de dados usados na API (`EventoDto`).
  - `exceptions`: Tratamento de exceções globais.
  - `gateway`: Implementações de interfaces para persistência (`EventoRepositoryGateway`).
  - `beans`: Configurações de beans do Spring.

- **Presentation**:
  - `EventoController`: Exposição da API REST.

---

## 🚀 Endpoints disponíveis


### Criar evento

Cria um novo evento no sistema.

```http
POST /api/v1/criarevento
Content-Type: application/json
```

**Request body (JSON):**

```json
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
```

**Response body (JSON):**

```json
{
  "mensagem": "Evento cadastrado com sucesso no banco de dados",
  "dados": {
    "id": "123",
    "nome": "Festival de Música Independente 22030",
    "descricao": "Evento com diversas bandas e artistas independentes apresentando seus trabalhos autorais.",
    "dataInicio": "2025-07-20T15:00:00",
    "identificador" "KAS654",
    "dataFim": "2025-07-20T23:59:00",
    "localEvento": "Parque Ibirapuera - São Paulo",
    "capacidade": 3000,
    "organizador": "Cultura Livre Produções",
    "tipo": "MUSICA"
  }
}
```

---

### Listar todos os eventos

Retorna uma lista com todos os eventos cadastrados.

```http
GET /api/v1/
```

**Response body (JSON):**

```json
[
  {
    "id": "123",
    "nome": "Festival de Música Independente 22030",
    "descricao": "Evento com diversas bandas e artistas independentes apresentando seus trabalhos autorais.",
    "dataInicio": "2025-07-20T15:00:00",
    "dataFim": "2025-07-20T23:59:00",
    "localEvento": "Parque Ibirapuera - São Paulo",
    "identificador" "KAS654",
    "capacidade": 3000,
    "organizador": "Cultura Livre Produções",
    "tipo": "MUSICA"
  }
]
```

---

### Buscar evento por identificador

Retorna os detalhes de um evento específico pelo seu identificador único.

```http
GET /api/v1/identificador/{identificador}
```

**Exemplo de requisição:**

```http
GET /api/v1/identificador/KAS654
```

**Response body (JSON):**

```json
{
  "id": "123",
  "nome": "Festival de Música Independente 22030",
  "descricao": "Evento com diversas bandas e artistas independentes apresentando seus trabalhos autorais.",
  "dataInicio": "2025-07-20T15:00:00",
  "dataFim": "2025-07-20T23:59:00",
  "identificador" "KAS654",
  "localEvento": "Parque Ibirapuera - São Paulo",
  "capacidade": 3000,
  "organizador": "Cultura Livre Produções",
  "tipo": "MUSICA"
}
```

---

### Observações importantes

* Todos os endpoints seguem o padrão REST.
* Os objetos enviados ou recebidos utilizam o DTO `EventoDto`.
* O endpoint de criação (`POST /criarevento`) retorna um `Map<String, Object>` contendo uma mensagem e os dados do evento recém-criado.
* Os identificadores de eventos são únicos e podem ser utilizados para operações de busca.


## ⚙️ Tecnologias utilizadas
- **Java 21**
- **Spring Boot**
- **Spring Data JPA**
- **H2 Database (dev/test)**
- **Maven**
- **Lombok**
- **SLF4J**

---

## 🏗️ Como rodar o projeto

### Pré-requisitos
- **JDK 21**
- **Maven 3.9+**
- (Opcional) Docker

### Executar localmente
```bash
# Clonar o repositório
git clone https://github.com/seu-usuario/eventclean.git
cd eventclean

# Rodar a aplicação
mvn spring-boot:run
```

Aplicação estará disponível em:  
```
http://localhost:8080/api/v1/
```

---

## 📂 Estrutura de pastas (resumida)

```
src/main/java/br/com/brunoedubems/EventClean
├── core
│   ├── entities
│   ├── enums
│   ├── gateway
│   └── usecases
├── infrastructure
│   ├── beans
│   ├── dtos
│   ├── exceptions
│   ├── gateway
│   ├── mapper
│   ├── persistence
│   └── presentation
└── EventCleanApplication.java
```

---

## 🔮 Possíveis evoluções
- Adicionar autenticação com **Spring Security (JWT)**.  
- Documentação de API com **Swagger/OpenAPI**.  
- Testes unitários e de integração.  
- Deploy containerizado via **Docker**.  
