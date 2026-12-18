# BigDecimal para dinheiro: usa corretamente e explica o porquê

O utilizador concluiu a Lição 2. Usou `BigDecimal` corretamente sem ajuda: criação a partir de texto, `add` encadeado com o resultado guardado (respeita a imutabilidade), `BigDecimal.valueOf(int)` e `compareTo(...) > 0` para a regra. Quiz: 3/4 à primeira tentativa. Falhou a pergunta "porque é que 10.00 + 58.02 + 31.98 dá 100.00000000000001", escolhendo "a soma de três valores perde um bit inteiro".

**Evidence**: `exercicios/0002/Carrinho.java` e `Encomenda.java`, revistos e executados pelo agente (saídas `100.01 / true` e `149.70 / true`). Pergunta de Produto: escolheu calcular o envio grátis *depois* do cupão, "porque já tem um desconto em cima do valor".

**Implications**:
- **Ideia errada corrigida:** imaginava o erro do double como uma perda grosseira ("perde um bit inteiro"). Depois do feedback, explicou de memória: "frações decimais não conseguem ser exatas em binário". Retestar com uma pergunta de aquecimento na Lição 3 (espaçamento).
- Padrão a acompanhar: omitiu o " €" pedido na saída esperada. Treinar o cumprimento exato de uma especificação.
- Misturava inglês e português nos nomes; decidiu que o código passa a ser sempre em inglês (ver NOTES.md). O "Client:" era, afinal, a tendência natural para escrever código em inglês.
- Nomeou `minimumValueToFreeShipping` uma regra que é "acima de" (exclusiva): ponto sobre nomes que descrevem mal a regra.
