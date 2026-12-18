# Lição 9: o record e o invariant estão certos; a scale do BigDecimal volta a ser o ponto fraco

Lição 9 concluída em 2026-12-07. Quiz 8/9: aquecimento 2/2, quiz final 6/7.

**Evidence**: o utilizador reportou o quiz e respondeu à pergunta de Produto. O agente correu `exercicios/0009/Cart.java` no JDK 25 e testou os methods com dados extra.

- **Quiz:** errou a 5 (`equals` entre `5.50` e `5.5`). Respondeu `true` porque "não reparei que o segundo price era 5.5". Acertou à segunda tentativa.
- **Código: lógica toda certa.**
  - Saída da especificação conforme.
  - `toLines` com espaços nos dois arrays: certo. O `trim`, o `parseInt` e os índices ficaram só em `toLines`, como pedido.
  - As validações estão na ordem certa: `(-1.00, -2)` falha pela quantidade.
  - As mensagens estão exatas: `Quantity must be positive: 0` e `Price cannot be negative: -1.00`.
  - Aceita o preço `0.00`, porque usa `signum() < 0`.
- **Nome do method:** `subTotal` em vez de `subtotal`. A lição dizia "os nomes têm de ser exatamente estes". É o mesmo desvio do teste da fase 1, ficou por corrigir lá e voltou aqui.
- **Carrinho vazio:** `subTotal(new OrderLine[0])` imprime `0` e não `0.00`, porque começa em `BigDecimal.ZERO`. É o bug do `Discount: 0` do teste, e o aquecimento da Lição 9 perguntou isto mesmo.
- **`null` como preço:** dá `NullPointerException` no `signum()`. Não era pedido; fica para quando chegar `Objects.requireNonNull` e as exceptions.
- **Pergunta de Produto:** respondeu bem à parte "onde vive a regra":
  - nos dois sítios;
  - a UI é a primeira defesa;
  - uma API pública pode ser chamada por Postman/cURL sem passar pelo formulário;
  - um object criado tem de ser sempre válido (invariant).

  Não respondeu se o preço `0.00` (brinde) deve ser aceite.

**Implications**:
- **Scale do BigDecimal: 3.ª evidência.** Foram o `Discount: 0` do teste, o quiz 5 e o carrinho vazio. Não é só distração: o modelo mental "o mesmo número = o mesmo valor" ainda vence. Ensinar `compareTo` vs `equals` e `setScale(2)` de forma explícita. Voltar a perguntar no aquecimento das Lições 10 e 11.
- **Nomes da especificação:** quando um ponto fica por corrigir, volta. Na revisão, pedir a correção explícita de cada ponto e confirmar.
- O raciocínio de Produto já está ao nível de defense in depth (defesa em camadas). Na fase 7 (Spring), ligar isto a Bean Validation (`@Valid`, resposta 400) e a `CHECK` constraints na base de dados. Será a 3.ª e a 4.ª camada da mesma regra.
- Pronto para a Lição 10 (GiftCard, encapsulation): já percebe porque é que o object tem de proteger as suas regras.

**Atualização (2026-12-07): exercício fechado.**
- Corrigiu o nome para `subtotal`.
- A soma começa agora em `BigDecimal.ZERO.setScale(2)`. Resultado: o carrinho vazio dá `0.00`, e um preço `2` × 3 dá `6.00`, porque o `add` fica com a maior scale das duas parcelas.
- Os dois pontos ficaram corrigidos à primeira: é a 1.ª vez que isto acontece desde a Lição 6.

**Preço 0.00: "sim, aceitar".** A razão que deu: o preço só não pode ser negativo, e o 0 não altera o carrinho. Já a quantidade mede a saída de stock, por isso tem de ser > 0. Separa bem o valor (preço) do movimento físico (quantidade).
- Nuance que ficou para trabalhar: o record não distingue um 0 intencional (um brinde) de um 0 por erro no catálogo.
- Retomar na L12 (enum) ou na L13: tornar o brinde explícito no tipo, para que o preço 0 tenha de ser uma decisão e não um acidente.
