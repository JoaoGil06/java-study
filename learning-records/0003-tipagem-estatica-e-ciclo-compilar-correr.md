# Tipagem estática e o ciclo compilar/correr: dominado

O utilizador concluiu a Lição 1: 4/4 no quiz à primeira tentativa, exercício e desafio feitos. A regra `boolean envioGratis = total > 100;` foi escrita sem `if`, que é a forma idiomática, e foi testada com a quantidade 2 (resultado `false`).

**Evidence**: `exercicios/0001/encomenda.java`, revisto e executado pelo agente. Perguntado de memória sobre o limite (2 × 50,00 € = 100 €), respondeu corretamente `false` e justificou do lado do negócio: "acima de 100" exclui os 100. Pensa nas regras de negócio nos seus limites, o que é um ponto forte a explorar.

**Implications**: pode avançar para dinheiro com `BigDecimal` (teaser do 0.1 + 0.2 já plantado). Pontos a reforçar mais à frente:
- O nome do ficheiro em minúsculas (`encomenda.java`) funciona com *compact source files*, mas falha com uma `public class Encomenda`. Reforçar a convenção PascalCase na fase 2 (classes).
- Deixou um "Client:" (em vez de "Cliente:") na saída: atenção ao detalhe nas strings visíveis ao utilizador final.
- O terminal do utilizador mostra bem os acentos: a regra "sem acentos" foi abandonada.
