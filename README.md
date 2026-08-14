# Payments API

API REST para gestão de pagamentos, construída em Java 17 com Spring Boot 4. CRUD versionado, mapeamento de DTOs com MapStruct, persistência em PostgreSQL via JPA e ambiente completo em Docker Compose.

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1-6DB33F?logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?logo=postgresql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?logo=docker&logoColor=white)

## Executando

### Docker Compose (recomendado)

```bash
docker compose up -d
docker compose logs -f app
```

### Local

Requer um PostgreSQL em execução e as variáveis de ambiente configuradas:

```bash
./mvnw spring-boot:run    # Linux/macOS
mvnw.cmd spring-boot:run  # Windows
```

A API sobe em `http://localhost:8080`.

## Endpoints

Base: `/api/v1/payments`

| Método | Rota | Status | Descrição |
|--------|------|--------|-----------|
| `GET`    | `/api/v1/payments`      | `200` | Lista todos os pagamentos |
| `GET`    | `/api/v1/payments/{id}` | `200` | Busca um pagamento por ID |
| `POST`   | `/api/v1/payments`      | `201` | Cria um pagamento |
| `PUT`    | `/api/v1/payments/{id}` | `200` | Atualiza um pagamento |
| `DELETE` | `/api/v1/payments/{id}` | `204` | Remove um pagamento |

### Exemplo

```bash
curl -X POST http://localhost:8080/api/v1/payments \
  -H "Content-Type: application/json" \
  -d '{"amount": 249.90, "payment_date": "2026-08-14T10:30:00"}'
```

## Estrutura

```
src/main/java/ursichDev/payments_api/
├── controller/     Endpoints REST
├── services/       Regras de negócio
├── repository/     Spring Data JPA
├── mapper/         Conversão entidade ↔ DTO (MapStruct)
├── dto/            Contratos de entrada e saída
└── model/          Entidade Payments
```

## Stack

| Categoria | Tecnologia |
|-----------|-----------|
| Linguagem | Java 17 |
| Framework | Spring Boot 4.1 |
| Persistência | Spring Data JPA + Hibernate |
| Banco | PostgreSQL |
| Mapeamento | MapStruct 1.6 |
| Boilerplate | Lombok |
| Build | Maven Wrapper |
| Container | Docker + Compose |

## Licença

[MIT](LICENSE)
