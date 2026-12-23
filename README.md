# Laet Motors API 🚗

API backend de uma loja de veículos, com cadastro de carros, documentação (laudo cautelar, chassi), fotos, cadastro de clientes e simulação de financiamento.

> 🚧 Projeto em desenvolvimento

## Tecnologias

- Java 25
- Spring Boot 4
- Spring Data JPA / Hibernate
- PostgreSQL 17
- Flyway
- Docker / Docker Compose

## Como rodar localmente

Pré-requisitos: Java 25 e Docker.

1. Suba o banco de dados:
   ```bash
   docker compose up -d
   ```
2. Rode a aplicação:
   ```bash
   ./mvnw spring-boot:run
   ```
3. A API fica disponível em `http://localhost:8080`.

## Roadmap

- [x] Fase 0 — Setup do projeto e banco de dados
- [ ] Fase 1 — Cadastro de veículos com validações
- [ ] Fase 2 — Fotos e documentos
- [ ] Fase 3 — Autenticação e perfis de usuário
- [ ] Fase 4 — Clientes e propostas
- [ ] Fase 5 — Financiamento
- [ ] Fase 6 — Avaliações
- [ ] Fase 7 — Deploy e CI