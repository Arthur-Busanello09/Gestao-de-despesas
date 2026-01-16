# 💰 Sistema de Gestão de Despesas

API REST desenvolvida com Spring Boot para controle de reembolsos corporativos. O sistema gerencia funcionários e despesas, incluindo um fluxo completo de aprovação e rejeição por gerência.

## 🚀 Tecnologias Utilizadas

* **Java 21**
* **Spring Boot 3**
* **PostgreSQL** (Banco de Dados Relacional)
* **JPA / Hibernate** (Persistência de Dados)
* **Lombok** (Produtividade e redução de código)
* **Maven** (Gerenciador de Dependências)

## ⚙️ Funcionalidades

- **Funcionários:** - Cadastro de novos colaboradores.
    - Listagem geral.
- **Despesas:**
    - Lançamento de despesas vinculadas a um funcionário.
    - Status automático inicial: `PENDENTE`.
    - Validação de regras de negócio na camada Service.
- **Fluxo de Aprovação (Regra de Negócio):**
    - Endpoint exclusivo para **Aprovar** (muda status para `APROVADA`).
    - Endpoint exclusivo para **Rejeitar** (muda status para `REJEITADA`).

## 🔌 Endpoints (Exemplos de Uso)

### 1. Criar Funcionário
`POST /funcionarios`
```json
{
  "nome": "Arthur Busanello",
  "email": "arthur@email.com",
  "cargo": "Desenvolvedor Backend"
}