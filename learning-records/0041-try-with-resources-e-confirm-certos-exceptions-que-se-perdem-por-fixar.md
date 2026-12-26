# try-with-resources e confirm() depois da cobrança certos; qual das duas exceptions sobe ainda por fixar

Em 2026-12-24 o utilizador reportou a Lição 37: aquecimento 3/4 (falhou a 4), "Quiz: errei a 3" (assumido: quiz final, 3/4), desafio feito "com alguma dificuldade", respondeu à pergunta de Produto. Caderno não reportado.

**Evidence:**
- Exercício `exercicios-passados/0037`: 8/8 testes, `Main` exato, **25/25 casos escondidos**. `confirm()` só depois do `charge`; `close()` sem `throws` e sem devolver duas vezes. A experiência do `Pool.java` também foi feita.
- Usou dois booleans (`isConfirmed`, `isOpenToReserve`) onde bastava um. Está certo; é só mais estado do que o preciso.
- Aquecimento 4 (`return` no `finally`) e quiz 3 (corpo e `close()` lançam os dois) errados. **É a mesma lacuna:** quando há dois resultados a sair do `try`, qual chega a quem chamou. Opções escolhidas desconhecidas. A do `finally` com `return` tinha saído certa no aquecimento da L36 (4/4).
- Produto: propôs dois modelos reais (reserva com prazo de 1 h; ou sem reserva, ganha quem pagar primeiro). Faltou escolher um e dizer o que a Rita vê.

**Implications:**
- O padrão reservar → cobrar → confirmar está escrito: serve de base às transações da fase 7. O erro do `isPaid = true` antes do `authorize()` (LR 0017) não se repetiu.
- Exceptions perdidas (return no `finally`, suppressed): perguntado com outra superfície nas perguntas 1 e 2 do aquecimento da L38. Voltar a perguntar no teste da fase 5.
- Não se sabe onde esteve a dificuldade do desafio: perguntado no chat.
- Perguntas de Produto: pedir uma escolha, e não só opções.
