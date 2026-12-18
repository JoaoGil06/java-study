# Lição 17 (debugger): os 3 bugs corrigidos, mas a linha do erro conta a partir de 0; `static` vs override ainda confunde

Lição 17 reportada em 2026-12-18. Quiz e aquecimento todos certos. Desafio feito. Não respondeu à pergunta de Produto ("não percebi a pergunta") e pediu para avançar.

**Evidence:**
- **Debugger usado de verdade**: mandou um ecrã do Variables suspenso no `PercentOff.discountFor` com `rate = 0` e `percent = 20` (o bug 2 apanhado no sítio). Tinha uma watch `cart` → `Cannot find local variable 'cart'`: procurou uma variável de outro frame no frame de cima. Ainda não usa o painel Frames para mudar de frame.
- **Código (`exercicios/0017/`, JDK 25)**: saída do `Main` exata (51.44). Casos escondidos 9/11: `equals` no `Cart` (3× `new String("MUG")` → 1 linha x3 20.25; `MUG`+`mug` → 2 linhas), `PercentOff` sem `double` (20/15/10/100/0 % certos), `4,50` → 4.50, `1.234,50` → exception. **Falha:** a mensagem diz `row 0: abc` e `row 1: 4,5,0`; o enunciado diz "a contar de 1", com o exemplo `row 1: abc`. Usou o índice `i` do array. É a 6.ª evidência de "certo só nos casos do `main`" (o `Main` nunca lança a exception).
- Só mandou a evidência do bug 2 (pedia-se uma por bug).
- **Quiz e aquecimento certos**, incluindo o `static` chamado por uma variável, mas diz que `static` e override "ainda fazem confusão": fluência sem confiança.

**Implications:**
- L17 fecha com a correção do número da linha (`i + 1`).
- `static` vs override precisa de outra forma, não de mais perguntas iguais: a prova do `@Override` (o javac recusa-o num `static`: `static methods cannot be annotated with @Override`, verificado no JDK 25) dá-lhe um teste que ele pode fazer sozinho no IDE. Voltar a perguntar na L19 e na revisão 2.
- Frames: na lição de JUnit ou seguinte, um momento em que tem de clicar num frame de baixo para ver uma variável.
- Perguntas de Produto: esta era longa (3 opções × 2 perguntas). Fazer as próximas mais curtas e com um cenário concreto.
