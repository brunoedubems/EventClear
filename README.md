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
```http
POST /api/v1/criarevento
```
**Request body (JSON):**
```json
{
  "nome": "Workshop Clean Architecture",
  "descricao": "Evento de estudo prático",
  "data": "2025-09-12"
}
```

**Response body (JSON):**
```json
{
  "Mensagem: ": "Evento cadastrado com sucesso no banco de dados",
  "Dados do evento: ": {
    "id": "123",
    "nome": "Workshop Clean Architecture",
    "descricao": "Evento de estudo prático",
    "data": "2025-09-12"
  }
}
```

---

### Listar eventos
```http
GET /api/v1/
```
**Response body (JSON):**
```json
[
  {
    "id": "123",
    "nome": "Workshop Clean Architecture",
    "descricao": "Evento de estudo prático",
    "data": "2025-09-12"
  }
]
```

---

### Buscar evento por identificador
```http
GET /api/v1/identificador/{identificador}
```
**Exemplo:**
```http
GET /api/v1/identificador/123
```

**Response body (JSON):**
```json
{
  "id": "123",
  "nome": "Workshop Clean Architecture",
  "descricao": "Evento de estudo prático",
  "data": "2025-09-12"
}
```

---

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
