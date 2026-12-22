# GC e memory leaks: exercício limpo, desta vez com as validações do enunciado

Em 2026-12-22 o utilizador reportou a Lição 25 (garbage collector e memory leaks): quiz final todo certo e exercício feito. Pediu para ignorar a pergunta de Produto.

**Evidence:**
- `exercicios/0025`: 12/12 testes, saída do `Main` exata, **26/26 casos escondidos**. Isto inclui as validações escritas no enunciado e que os testes visíveis não cobriam (`null`/em branco no `open` e no `close`, capacidade 0 e negativa, código rejeitado sem mudar o histórico).
- Parte A: trocou o `clear()` por `carts.remove(sessionId)`. Percebeu que o leak está na reference do `Map`, não no conteúdo do carrinho.
- Parte B: o limite está na lista guardada (corta o último ao passar da capacidade), não só no que o `codes()` devolve. O `codes()` devolve uma cópia (`List.copyOf`).
- Não reportou o laboratório (`LeakDemo`) nem a classificação. O commit ainda não estava feito.

**Implications:**
- "Leak = alcançável mas inútil" e "o limite está no que guardas" estão adquiridos. Entram nos aquecimentos espaçados.
- O padrão da LR 0029 (as validações do enunciado ficam por fazer) não se repetiu. Continuar a vigiar, mas sem medidas extra.
- A seguir: L26 (recursão em linha reta), depois o Exercício C da L23. A fase 3 continua com wrappers e com equals/hashCode.
