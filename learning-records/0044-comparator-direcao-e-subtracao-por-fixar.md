# Comparator: a cadeia de critérios sai, mas a direção e a armadilha da subtração não estão fixadas

Em 2026-12-26 o utilizador reportou a Lição 40: aquecimento 4/4, quiz final 2/4 (falhou a 1, o sinal do `compare`; e a 2, a subtração), "ainda me confundem as ordenações". Respondeu à pergunta de Produto. Drag and drop e caderno não reportados.

**Evidence:**
- O passo 1 (`sortedBy`) foi escrito a partir da solução que lhe dei no chat, depois de um primeiro exemplo que não percebeu. Nos passos 2 e 3 escreveu ele o critério.
- No passo 3 pôs o `.reversed()` no fim da cadeia e inverteu tudo; corrigiu depois de lhe explicar o alcance.
- `largestFirst` e `packingQueue` usam `orderB.total().subtract(orderA.total()).intValue()`: é a subtração da pergunta 2, e o `intValue()` faz de `120.90` e `120.10` um empate. Já lho tinha perguntado no chat e ficou por responder.
- Os 5 testes e os 12 casos escondidos passavam na mesma: nenhum tinha totais a menos de 1 € de distância. Acrescentados 2 testes, vermelhos com o código dele.
- Três chamadas ao `sort`, quando se pedia uma: os passos 2 e 3 não reutilizam o `sortedBy`.
- Aquecimento: acertou o argumento do `orElse` (à 3.ª vez que foi perguntado).

**Implications:**
- L40 fica aberta até os 2 testes novos estarem verdes. Perguntar o sinal do `compare` e a subtração nos aquecimentos das L41 e L42.
- Escrever a lambda à mão obriga-o a pensar no sinal: insistir em `comparing(Order::total).reversed()`, que se lê como a frase.
- Perante um conceito novo, a analogia concreta (fotocópia e papel com a regra) resultou melhor do que listar os erros do código dele.
- Nos meus casos de teste com dinheiro, incluir sempre diferenças de cêntimos.
- **Atualização (mesmo dia):** L40 fechada. 7/7 testes, `Main` exato, 12/12 escondidos, um só `sort`. O `packingQueue` segue a solução mostrada no chat; o `largestFirst` é dele, com `orderB.total().compareTo(orderA.total())` (argumentos trocados para ordem decrescente), certo. Não respondeu às perguntas finais (previsão da direção, porque não subtrair): estão no aquecimento da L41, e o passo 3 da L41 pede dois critérios encadeados de raiz.
