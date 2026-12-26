# Domain exceptions e defensive copies escritas sem falhas; o rollback do Spring com checked ainda por fixar

Em 2026-12-24 o utilizador reportou a Lição 36: aquecimento 4/4, "Quiz: errei a 3" (assumido: quiz final, 3/4), exercício terminado, respondeu à pergunta de Produto. Caderno e classificação não reportados.

**Evidence:**
- Exercício `exercicios-passados/0036`: 8/8 testes, `Main` exato, **23/23 casos escondidos**. `catch` só de `CardDeclinedException`, decide por `e.reason()`, fields `private final`.
- `ChargeReport` com `List.copyOf` nas duas listas, no compact constructor. Aquecimento com a `Wishlist` (lista partilhada) certo.
- Quiz final 3 (checked no Spring: a encomenda fica gravada): errado. Opção escolhida desconhecida.
- Dois `if` seguidos sobre o enum: um motivo novo em `DeclineReason` não entraria em lista nenhuma, sem erro.
- Produto: diz o motivo, manda falar com o banco, propõe outro cartão e dá um prazo. Muito bom no passo seguinte. Faltou separar o que se pode dizer (expirado) do que não se deve (perdido, roubado, suspeita de fraude).

**Implications:**
- **Defensive copies: lacuna fechada na escrita** (LR 0039), incluindo no `record`. Basta espaçar.
- **Rollback por omissão só com unchecked**: por fixar. O conceito foi dado só em texto, sem ele ter visto uma transação. Perguntado no aquecimento da L37 e sugerido no exercício (reserva que se desfaz). Voltar a perguntar daqui a algumas lições, e a sério na fase 10.
- Switch expression exaustivo sobre enums (L12) não lhe sai espontaneamente: criar uma ocasião para o praticar.
