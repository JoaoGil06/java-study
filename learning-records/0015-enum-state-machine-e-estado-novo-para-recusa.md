# Lição 12: enum e state machine dominados; `valueOf` case-sensitive falhou no quiz; códigos promocionais confundidos com tipos

Lição 12 reportada em 2026-12-13. Aquecimento: tudo certo (inclui static method sem `this`, a falha da L11). Quiz final: 5/6. Drag and drop: 7/8. Exercício e desafio feitos.

**Evidence**: reportado pelo utilizador. O agente correu `exercicios/0012/` no JDK 25: saída igual à do desafio, e os casos extra anunciados (CANCELLED→PAID, PAID→PAID, PENDING→DELIVERED, SHIPPED→RETURNED, `valueOf("islands")`, estado inalterado após `moveTo` recusado): todos certos.

- **Quiz 2 errado:** `OrderStatus.valueOf("paid")`. A resposta certa é `IllegalArgumentException` ao correr (distingue maiúsculas). Ponto importante para o backend: é a validação de input vindo de pedidos HTTP (fase 8, o Spring converte com o mesmo `valueOf` e devolve 400).
- **Drag and drop: códigos promocionais classificados como enum.** Confusão entre o *código* (`XMAS10`, dados que o Marketing cria) e o *tipo* de desconto (percentagem, fixo: comportamento em código). A Lição 13 (secção 5 e drag and drop) ataca esta distinção diretamente.
- **Código limpo:** switch expression sem `default`, `case RETURNED, CANCELLED -> false`, `moveTo` valida antes de mudar (Tell, Don't Ask), `IllegalStateException` com a mensagem exata. `moveTo(null)` dá `IllegalStateException: Cannot move from PENDING to null` (não especificado; numa API real seria `IllegalArgumentException`/NPE à entrada: comentar quando chegar a validação, fase 8).
- **`main` sem casos de teste próprios**, de novo (pedido na L11). A L13 torna-o obrigatório: ficheiro `Checks.java` com cada exemplo do enunciado, saída colada no relatório.
- **Pergunta de Produto (cancelar SHIPPED): resposta certa, um estado novo**, com boa justificação de negócio: reembolsos, comunicação com transportadoras, e dados para journeys de utilizador e personas (pensamento de Produto forte). Ficou por dizer:
  - **porque é que a seta `SHIPPED → CANCELLED` estraga:** o `CANCELLED` passa a misturar duas realidades. Uma encomenda que nunca saiu do armazém (reembolso total, stock volta logo) e uma que fez ida e volta (o pacote tem de chegar e ser inspecionado antes de voltar ao stock; os portes já foram gastos). Relatórios e regras que olham para `CANCELLED` passam a mentir;
  - **o fluxo:** `SHIPPED → DELIVERY_REFUSED` (ou `RETURNED_TO_SENDER`) → quando o armazém recebe e inspeciona, segue para reembolso; o stock só volta depois da inspeção;
  - **quem paga os portes de volta** é uma regra de negócio por decidir (política da loja, direito de livre resolução).

**Implications**:
- `valueOf` case-sensitive: perguntado no aquecimento da L13 (com "Mainland"); voltar a perguntar na L15 ou na revisão acumulada de janeiro, e de novo na fase 8.
- Código vs tipo de desconto: verificar no drag and drop da L13.
- O hábito de testar casos limite ainda não existe: verificar o `Checks.java` da L13.
- Próxima: Lição 13 (interfaces + polymorphism, DiscountPolicy), criada em 2026-12-13.
