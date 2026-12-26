# try/catch/finally limpo à primeira; volta a achar que um record copia a lista que recebe

Em 2026-12-24 o utilizador reportou a Lição 35 (exceptions): aquecimento 3/4, quiz final todo certo, exercício terminado, respondeu à pergunta de Produto. Classificação e caderno não reportados.

**Evidence:**
- Exercício `exercicios/0035`: 7/7 testes, `Main` exato, **16/16 casos escondidos** à 1.ª. `connect()` fora do `try`, `catch` só de `IllegalStateException` dentro do ciclo, `disconnect()` no `finally`, `null` recusado antes de ligar.
- Aquecimento, pergunta 2 (`record Order(List<String> lines)`, `add` na lista original): respondeu "1: o record copiou a lista". O certo é 2: a lista é partilhada.
- Overflow no quiz final (não lança exception): certo.
- Produto: 3 tentativas, depois um período para a Rita atualizar o cartão, e só então cancelar. Muito bom. Faltou avisar a Rita logo na 1.ª recusa e separar os motivos (um cartão expirado não se resolve a repetir).

**Implications:**
- O fluxo de exceptions está verificado na escrita: a L36 pode partir daqui.
- **Defensive copies: lacuna confirmada**, e não só "exposta" (LR 0038). É da mesma família de final ≠ immutable e da reference guardada na `Page` (LR 0035). Passou a L33 sem exercício. Perguntar no aquecimento da L36 com outro contexto e pôr no exercício um `record` ou class que recebe uma `List`, para o praticar a escrever.
- O exercício curto (um method, ~10 min, problema de backend) foi feito no próprio dia: manter o formato.
- **Atualização (mesmo dia):** à pergunta "o que corria mal sem o `List.copyOf` no `ChargeReport`?", respondeu que a lista podia ser alterada fora do method que a cria, sem ninguém dar por isso. Certo: percebe a consequência. Falta vê-lo escrever a cópia (passo 3 da L36).
