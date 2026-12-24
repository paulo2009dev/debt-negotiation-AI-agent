**Agente de Negociação de Dívidas**

Projeto de estudo em Java que calcula o saldo de uma dívida em atraso e simula
um parcelamento de acordo com o valor que o cliente pode pagar por mês.

O objetivo final é um agente de IA que negocia por chat, enquanto os cálculos e
as regras ficam no código Java. Todos os dados são fictícios.

**O que já funciona**

- Cálculo de multa (2%) e juros simples (1% ao mês, proporcional aos dias)
- Dívidas que ainda não venceram não recebem multa nem juros
- Simulação de parcelas a partir do valor mensal, com ajuste de centavos na última
- Recusa de propostas acima de 92 parcelas ou com parcela abaixo de R$ 20,00

**Exemplo**

Dívida de R$ 1.000,00 com 171 dias de atraso e cliente que pode pagar R$ 300,00:

```
Saldo: R$ 1077.00
Quantidade de parcelas: 4
Valor da parcela: R$ 269.25
```

**Tecnologias**

Java 21, Maven e JUnit 6

**Próximas etapas**

- [x] Regras de negócio em Java, com testes
- [ ] API REST com Spring Boot e PostgreSQL
- [ ] Agente de IA com Spring AI
- [ ] Página de chat publicada na internet