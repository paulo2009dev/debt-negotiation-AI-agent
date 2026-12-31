Versão em português logo abaixo

DEBT NEGOTIATION AI AGENT

A Java REST API that manages overdue debts and simulates installment plans based on how much the customer can pay per month.

The final goal is an AI agent that negotiates with customers through a chat. The AI will handle the conversation, while every calculation and business rule stays in tested Java code. This is a study project and all data is fictional.

STATUS:
The API and database stage is complete. The AI stage is next.

WHAT IT DOES TODAY:

- Receives debt data as JSON, validates it and stores it in a PostgreSQL database
- Finds a stored debt by its ID
- Calculates the updated balance, with a 2% late fee and 1% simple monthly interest, proportional to the days overdue
- Simulates installments from the monthly amount the customer can pay, adjusting the cents in the last one
- Rejects plans with more than 92 installments or with installments below R$ 20.00
- Returns proper HTTP status codes: 201 for created, 400 for invalid data and 404 for not found

ENDPOINTS

| Method | Path | Description |
|---|---|---|
| GET | `/status` | Checks if the API is running |
| POST | `/simulacoes` | Simulates an installment plan |
| POST | `/dividas` | Creates a debt |
| GET | `/dividas/{id}` | Finds a debt by ID |

EXAMPLE

Request to `POST /simulacoes`:

```json
{
  "cliente": "Ana Ribeiro",
  "valorOriginal": 1000.00,
  "vencimento": "2026-07-05",
  "valorMensal": 300.00
}
```

Response on December 24, 2026 (172 days overdue):

```json
{
  "cliente": "Ana Ribeiro",
  "saldo": 1077.33,
  "aprovada": true,
  "quantidadeDeParcelas": 4,
  "valorDaParcela": 269.34,
  "valorDaUltimaParcela": 269.31
}
```

TECH STACK:

Java 21, Spring Boot 4, Spring Data JPA, Hibernate, Bean Validation, PostgreSQL, Maven and JUnit

HOW TO RUN:
1. Install Java 21 and PostgreSQL.
2. Create a database named `negociador` and run:

```sql
CREATE TABLE dividas (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    cliente VARCHAR(100) NOT NULL,
    valor_original NUMERIC(12, 2) NOT NULL,
    vencimento DATE NOT NULL
);
```

3. Set the `DB_PASSWORD` environment variable with the password of your `postgres` user.
4. Run the `NegociadorApplication` class and open `http://localhost:8080/status`.

ROADMAP

- [x] Business rules in Java, with automated tests
- [x] REST API with Spring Boot and PostgreSQL
- [ ] Understanding customer messages with AI
- [ ] Negotiation agent with Spring AI
- [ ] Public chat page

------------- pt-br:

AGENTE DE IA PARA NEGOCIAÇÃO DE DÍVIDAS

API REST em Java que gerencia dívidas em atraso e simula parcelamentos de acordo com o valor que o cliente pode pagar por mês.

O objetivo final é um agente de IA que negocia com o cliente por chat. A IA vai cuidar da conversa, enquanto todos os cálculos e regras de negócio ficam em código Java testado. É um projeto de estudo, e todos os dados são fictícios.

STATUS:
A etapa da API e do banco de dados está pronta. A próxima é a de IA.

O QUE JÁ FUNCIONA:
- Recebe os dados da dívida em JSON, valida e grava em um banco PostgreSQL
- Consulta uma dívida cadastrada pelo ID
- Calcula o saldo atualizado, com multa de 2% e juros simples de 1% ao mês, proporcionais aos dias de atraso
- Simula parcelas a partir do valor mensal que o cliente pode pagar, ajustando os centavos na última
- Recusa planos com mais de 92 parcelas ou com parcelas abaixo de R$ 20,00
- Responde com os códigos HTTP adequados: 201 para criado, 400 para dados inválidos e 404 para não encontrado

ENDPOINTS

| Método | Caminho | Descrição |
|---|---|---|
| GET | `/status` | Verifica se a API está no ar |
| POST | `/simulacoes` | Simula um parcelamento |
| POST | `/dividas` | Cadastra uma dívida |
| GET | `/dividas/{id}` | Consulta uma dívida pelo ID |

O exemplo de requisição e resposta está na versão em inglês, acima.

TECNOLOGIAS:
Java 21, Spring Boot 4, Spring Data JPA, Hibernate, Bean Validation, PostgreSQL, Maven e JUnit

COMO EXECUTAR:
1. Instale o Java 21 e o PostgreSQL.
2. Crie um banco chamado `negociador` e rode o comando `CREATE TABLE` mostrado na versão em inglês.
3. Defina a variável de ambiente `DB_PASSWORD` com a senha do seu usuário `postgres`.
4. Rode a classe `NegociadorApplication` e abra `http://localhost:8080/status`.

PRÓXIMAS ETAPAS:
- [x] Regras de negócio em Java, com testes automatizados
- [x] API REST com Spring Boot e PostgreSQL
- [ ] Interpretação das mensagens do cliente com IA
- [ ] Agente de negociação com Spring AI
- [ ] Página de chat pública
