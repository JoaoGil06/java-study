# Wrappers percebidos; o overflow e a reatribuição de um parâmetro voltam a falhar

Em 2026-12-22 o utilizador reportou a Lição 27 (wrapper classes e autoboxing). Disse que "já não foi assim tão fácil". Respondeu à pergunta de Produto.

**Evidence:**
- Aquecimento 2/4. Falhou o overflow (`long ms = 30 * 24 * 60 * 60 * 1000`, que dá -1702967296) e o `reset(cart) { cart = new Cart(); }` (o carrinho continua com 2 artigos).
- Quiz final 2/3. Falhou quem escolhe entre `remove(int)` e `remove(Object)`: é o javac, em compile time.
- Exercício `exercicios/0027`: 16/16 testes e `Main` exato, mas **22/25 casos escondidos**. Os 3 que falham estão escritos no enunciado:
  - A: uma encomenda de convidado (`customerId` null) com sessão 42 dá NPE, porque o `equals` é chamado sobre `order.customerId()`.
  - B: `isLow` com o limite 0 ou -1 num SKU sem stock dá `true`, por causa do atalho `available == 0 → true`.
  - C está certo, mas com um `for` + `remove(i)` em vez de remover pelo valor. Só funciona porque o `add` não deixa repetidos.
- Produto: testar com ids abaixo e acima de 127. Está certo (são valores de cada lado da fronteira). Faltou dizer que nos testes os ids eram pequenos e em produção não, e que o IntelliJ avisa quando se usa `==` entre `Long`.

**Implications:**
- **Overflow silencioso: 3.ª evidência** (LR 0010, 0011). Não é falta de exposição: o modelo "o resultado vai para um `long`, logo cabe" não está corrigido. É preciso um exercício que o obrigue a ver que o tipo da conta vem dos operandos e não da variável à esquerda.
- **A reatribuição de um parâmetro falhou**, apesar de a LR 0029 dizer que estava adquirida. "Pass-by-value adquirido" era otimista. Volta ao aquecimento espaçado.
- **Overload resolution em compile time continua frágil** (já tinha sido pedido reforço). Voltar a perguntá-lo noutro contexto.
- Volta o padrão da LR 0029: o limite 0/negativo e o null do outro lado do `equals` estavam escritos no enunciado e não nos testes visíveis. Pedir a checklist "li cada caso do enunciado" antes de reportar.
