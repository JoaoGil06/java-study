# Lição 18 (JUnit): os 6 mutantes apanhados e o "row 1" percebido como problema de quem lê

Lição 18 reportada em 2026-12-18. Quiz e aquecimento todos certos. Desafio feito. Respondeu à pergunta de Produto.

**Evidence:**
- **Código (`exercicios/0018/`), corrido por mim com o JUnit 6.1.3 na consola:** os 10 testes do utilizador estão verdes no seu código e no de referência. **Os 6 mutantes ficaram vermelhos**: M1 `row i` (1 vermelho), M2 sem trocar a vírgula (1), M3 `==` no `Cart` (1), M4 cheio aos 19 (3), M5 sem limite (1), M6 `Parcel` sem tratar o `null` (1). É a 1.ª vez que os testes **escritos pelo utilizador** apanham os bugs, em vez de passarem só nos casos do `main`: a fronteira 20/21 foi testada dos dois lados, como pedia o enunciado.
- `Parcel` certo: o `null` é verificado antes do `setScale`, e o id é verificado primeiro (`(null, null)` → `Parcel id is required`). Fecha a correção que ficou por fazer no teste da fase 2.
- `OrderImport` com `i + 1` e o `catch` só à volta do preço.
- **Pormenores de estilo, não erros:** a variável do valor esperado chama-se `assertion` (o costume é `expected`); `new BigDecimal("4.50").setScale(2, ...)` repete o que o literal já diz; a lista dos 20 SKU está copiada em 3 testes; o `Integer.parseInt` da quantidade está fora do `try` (uma quantidade ilegível sai como `NumberFormatException` crua, mas o enunciado não o pedia).
- **Produto:** "a contagem na nossa língua começa em 1; quem lê confunde a linha errada e a encomenda da Rita tem problemas". Acertou no essencial (quem lê é uma pessoa, e conta a partir de 1). Faltou o concreto: a pessoa da operação abre a 1.ª linha (MUG, que está certa), não vê nada de errado ou "corrige" a linha boa, e a encomenda da Rita fica parada (ou sai com um preço mexido) enquanto a linha das meias continua por resolver.

**Implications:**
- O padrão "certo só nos casos do `main`" (6 evidências até à L17) teve aqui a 1.ª contra-evidência forte: escreveu sozinho os testes da fronteira. Continuar a pedir casos-limite escritos pelo utilizador, já não só os meus.
- Mensagens de erro são para pessoas: ligar isto aos logs (fase 6) e às mensagens de erro da API (`ProblemDetail`, Etapa B).
- Nomes nos testes (`expected`/`actual`, Arrange/Act/Assert, helper para dados repetidos): voltar na "JUnit a fundo" (fase 6), com `@ParameterizedTest` a eliminar os 3 arrays copiados.
- Próxima: Git (ponte 3/4). Mover `exercicios/0018` para `exercicios-passados/` ao criar a lição.
