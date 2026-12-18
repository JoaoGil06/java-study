# Teste da fase 1: lógica sólida em todos os casos-limite; a saída volta a desviar-se da especificação

Teste da fase 1 feito em 2026-12-06. Quiz 13/13.

**Evidence**: o agente correu `exercicios/teste-fase-1/Checkout.java` no JDK 25, comparou com a saída esperada e testou os methods com dados extra.

- **Lógica: tudo certo.**
  - `shippingFor` nas fronteiras: 100 → 2.99, 100.01 → 0.00, 50 → 4.99, 50.01 → 2.99.
  - `allocate` com restos 0, 1 e 2, com `count` 1 e 4 e com 0.02 € dá sempre a soma certa, e os cêntimos a mais vão para as primeiras prestações.
  - `isValid` aceita espaços, tabs e maiúsculas/minúsculas misturadas, e rejeita `BLACK 25` e `BLACK250`.
  - O desconto de 25% sobre 133.34 dá 33.335, que arredonda para 33.34 com `HALF_UP`. O total fica em exatamente 100.00 e paga portes, como deve.
  - `new BigDecimal[count]` desta vez: o magic number da Lição 6 não voltou.
- **Saída: não conforme em 2 linhas.** O comparador do teste mostraria ✗.
  - Falta a linha em branco entre as duas encomendas, que a especificação pede explicitamente.
  - `Discount: 0 €` em vez de `0.00 €`. A causa é `BigDecimal.ZERO`, que tem scale 0.
- **Assinatura:** `subTotal` em vez de `subtotal` (especificação). O parâmetro `Customer` está em maiúscula, contra a convenção de variáveis em camelCase.
- **Explicações:**
  1. BigDecimal vs double: boa. Explicou o binário com a analogia de 10/3 e descreveu o BigDecimal como "inteiro + escala". O exemplo da fronteira dos portes está certo na intuição (`new BigDecimal(100.01)` = 100.01000000000000511…), mas o bug real aparece quando as somas se acumulam. Exemplo verificado: 10 × 10.01 somado em double dá 100.10000000000001.
  2. Stack/heap com `allocate`: correta e precisa (a frame sai da stack, o array fica no heap, a referência é devolvida).
  3. Overflow: incompleta.
     - Não diz que é **silencioso**, nem que dá a volta para negativo. Foi exatamente o erro do quiz da Lição 8.
     - "Widening para long" só afasta o limite. Não referiu `Math.addExact`.

**Implications**:
- **Desvio da especificação, 6.ª vez**, de novo sem correr o comparador antes de dizer "terminei". A lógica de negócio já não é o problema; o problema é o hábito de verificar. A fase 1 fecha quando a saída der ✓. Não precisa de lição de reforço sobre conteúdos.
- Na fase 2, mostrar `BigDecimal.ZERO` vs `new BigDecimal("0.00")` (scale) e, quando chegarem os testes (fase 6), lembrar este caso: um teste automático com `assertEquals` teria apanhado as duas linhas.
- O "overflow é silencioso" ainda não está consolidado (2.ª evidência). Voltar a perguntá-lo no aquecimento das próximas 2 lições (espaçamento).

**Atualização (2026-12-06): fase 1 aprovada, nota 17,8/20.** Corrigiu `Discount: 0.00` e a linha em branco, e o comparador dá ✓. A linha em branco ficou no fim de `printCheckout` e não no `main`, o que deixa uma linha a mais no fim; o comparador ignora-a. `subTotal` e `Customer` ficaram por corrigir: 3.ª vez que um ponto apontado escapa na correção (antes foi o `[3]` da Lição 6, duas vezes).

| Parte | Peso | Nota |
|---|---|---|
| Quiz | 8 | 8,0 |
| Código | 8 | 6,5 |
| Explicações | 4 | 3,3 |

- O código perdeu 1 ponto porque a 1.ª entrega não era conforme e 0,5 pelas convenções de nomes.
- Nas explicações, a 3.ª valeu metade.
