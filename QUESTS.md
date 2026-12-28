# 🗺️ Quests do Davi

Acompanhamento das quests propostas pelo Alexandre. **Última atualização:** 28/12/2026

| Quest | Status | Entregas | Pull request |
|---|---|:---:|:---:|
| [1. Testes](#quest-1-testes) | 🔎 Em revisão | 5 de 5 | [#2](https://github.com/megalexandre/springboot-initial-setup/pull/2) |
| [2. Banco de dados](#quest-2-banco-de-dados) | 🔎 Em revisão | 5 de 5 | [#2](https://github.com/megalexandre/springboot-initial-setup/pull/2) |
| [3. Observabilidade](#quest-3-observabilidade) | ⬜ Não iniciada | a definir | - |

**Legenda:** ⬜ Não iniciada · 🚧 Em andamento · 🔎 Em revisão · ✅ Concluída

> [!IMPORTANT]
> **Próximos passos com o Alexandre:** revisar o [PR #2](https://github.com/megalexandre/springboot-initial-setup/pull/2) e definir o escopo da quest 3.

---

## Quest 1: Testes

**Objetivo:** fazer todos os testes do projeto passarem.

- [x] Validação dos dados de entrada, com resposta `400` e a lista de erros
- [x] Listagem de pessoas em CSV
- [x] Busca de pessoas com filtro (`QUERY /api/person/search`)
- [x] 12 cenários do Cucumber passando
- [x] 6 testes do JUnit passando

<details>
<summary><strong>Como conferir</strong></summary>

No terminal do Dev Container:

```bash
mvn test
```

</details>

## Quest 2: Banco de dados

**Objetivo:** trocar o armazenamento em memória por um banco PostgreSQL.

- [x] PostgreSQL 17 no Dev Container, via [Docker Compose](.devcontainer/docker-compose.yml)
- [x] [`Person`](src/main/java/com/exemplo/springinitialsetup/core/model/Person.java) e [`Phone`](src/main/java/com/exemplo/springinitialsetup/core/model/Phone.java) como entidades JPA
- [x] Repositório com Spring Data JPA
- [x] [Carga inicial](src/main/resources/seed) com 202 pessoas e 300 telefones
- [x] Testes isolados da carga grande, usando só 2 pessoas

<details>
<summary><strong>Como conferir</strong></summary>

1. Execute **Dev Containers: Rebuild Container** para subir o banco.
2. Inicie a aplicação com `mvn spring-boot:run`.
3. Em outro terminal, busque todas as pessoas:

   ```bash
   curl -X QUERY http://localhost:8080/api/person/search
   ```

</details>

> [!WARNING]
> As tabelas são recriadas a cada inicialização (`ddl-auto: create`), então os dados cadastrados manualmente se perdem.

## Quest 3: Observabilidade

**Objetivo:** a definir com o Alexandre.

- [ ] Definir o escopo
