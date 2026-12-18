# Conditionals e loops: dominados, e primeira saída exatamente conforme a especificação

O utilizador concluiu a Lição 4: quiz todo certo (aquecimento incluído) e todos os desafios feitos. Programou sozinho a allocation justa (`if` dentro de `for`, resto repartido cêntimo a cêntimo) e os portes por escalões com `if / else if / else`.

**Evidence**: `exercicios/0004/Installments.java` e `Shipping.java`, executados pelo agente (2026-12-03). Portes testados nos quatro valores-limite (20.00, 50.00, 100.00, 100.01): as quatro saídas batem caractere a caractere com a especificação, incluindo `Shipping: 0.00 €` (evitou a armadilha do `BigDecimal.ZERO` a imprimir `0`). Allocation: 100.01 → 33.34 · 33.34 · 33.33; 200.00 → 66.67 · 66.67 · 66.66; 0.06 → 0.02 × 3; soma sempre exata. Usou `RoundingMode.DOWN`, por isso o remainder nunca fica negativo.

**Implications**:
- **O padrão recorrente de desvio da especificação (Lições 2 e 3) não apareceu desta vez.** A tabela de saída esperada com valores-limite resultou. Continuar a dar especificações exatas em tabela; na fase 6 (JUnit) transformar estas tabelas em testes automáticos.
- Ordem das condições (`> 100` antes de `> 50`) correta: percebe que o primeiro teste verdadeiro ganha.
- Duplicação ainda presente: `new BigDecimal("100")` e `"50"` escritos dentro das condições, e a lógica da allocation só funciona copiando o ficheiro e mudando o valor. Motivação direta para **methods** (Lição 5): `shippingFor(total)` e `allocate(amount, count)`.
- A trace table pedida não foi enviada: não é bloqueante, mas retomar a técnica no aquecimento da Lição 5.
