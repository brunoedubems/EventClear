# EventClean API

API para gerenciamento de eventos, desenvolvida em **Java 17** com **Spring Boot**.

---

## 🚀 Tecnologias Utilizadas
- Java 17
- Spring Boot
- Spring Data JPA
- H2 / MySQL / PostgreSQL (dependendo do ambiente)
- Maven

---

## 📌 Endpoints Principais

### Criar Evento
**POST** `/eventos`

#### Exemplo de Body (JSON)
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

#### Resposta de Sucesso
```json
{
  "id": 1,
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

---

### Buscar Evento por ID
**GET** `/eventos/{id}`

#### Resposta de Sucesso
```json
{
  "id": 1,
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

---

## 🛠️ Como rodar o projeto localmente

1. Clonar o repositório:
```bash
git clone https://github.com/seu-repositorio/eventclean.git
```

2. Entrar na pasta do projeto:
```bash
cd eventclean
```

3. Rodar com Maven:
```bash
./mvnw spring-boot:run
```

4. Acessar no navegador ou via Postman/Insomnia:
```
http://localhost:8080/eventos
```

---

## 📊 Diagrama Simplificado

```mermaid
graph TD;
    Controller-->Service;
    Service-->Repository;
    Repository-->Database;
```

---

