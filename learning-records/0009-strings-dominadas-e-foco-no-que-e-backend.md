# Strings dominadas; recusa exercícios de apresentação na consola

Lição 7 concluída em 2026-12-06: quiz 7/7 (aquecimento incluído), incluindo a pergunta de concatenação `"Qty: " + 2 + 3` (falhou o equivalente na Lição 6: equívoco corrigido). `exercicios/0007/Coupon.java` correto e conforme à especificação (executado pelo agente): `trim().toUpperCase()` guardado numa variável e comparado com `equals`. Usou o operador ternário (`cond ? a : b`) sem ele ter sido ensinado: já o conhece.

Não fez o desafio `Receipt.java` (alinhar colunas com `formatted`) por o considerar pouco útil. **Tem razão no essencial**: num backend a saída é JSON para outro programa, não texto alinhado para um humano. `formatted` volta a aparecer em mensagens de log e de erro, que é onde vale a pena. Não respondeu à pergunta de Produto sobre o código `XMAS10` (onde deviam viver os códigos promocionais): retomar quando chegarmos a bases de dados (fase 7) ou a configuração.

**Evidence**: Lição 6 também fechada: `Installments.java` com `new BigDecimal[count]` e `printInstallments(total, installments)`, saída conforme.

**Implications**:
- Exercícios devem ter relevância visível para backend (regras de negócio, input vindo de fora, dados, erros). Evitar exercícios de apresentação/formatação de consola. Registado em NOTES.md.
- Quando reporta "fiz todos" agora diz explicitamente o que não fez: bom sinal sobre o padrão de verificação (LR 0008).
