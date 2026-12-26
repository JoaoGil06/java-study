# Contrato equals/hashCode verificado no Variant; o SkuMap foi feito com um HashMap por dentro

Em 2026-12-23 o utilizador reportou a Lição 32 (`HashMap` por dentro): drag and drop todo certo, quiz com só a última errada, exercício "terminado", respondeu à pergunta de Produto.

**Evidence:**
- Exercício `exercicios/0032`: 15/15 testes, `Main` exato, 35/35 casos escondidos. Mas o `SkuMap` guarda tudo num `HashMap<String, Integer>`, que o enunciado e o comentário do ficheiro proibiam. O `bucketOf` está certo, mas o `put` e o `get` nunca o usam. Os testes não verificam a restrição.
- `Variant`: `@Override equals(Object)` com `instanceof`, `Objects.hash(sku, size)`, `label` de fora. Certo à primeira.
- Quiz: "errei a última" (assumido: a 4 do quiz final, a key que muda depois do `put`). No código fez o certo, ao deixar o `label` fora do `hashCode`.
- `bucketOf`: `Math.floorMod(skuHash % numOfBuckets, numOfBuckets)`. O `%` está a mais; o resultado é o mesmo.
- Produto: viu que se perde o stock por cor e que é preciso pedir a contagem por cor. Disse que o total continuaria certo: só é verdade para o stock já existente. Um `put` da M azul substitui o value da M vermelha, e o total também fica errado.

**Implications:**
- O contrato `equals`/`hashCode` (exposto desde a LR 0033) está agora verificado na escrita.
- **Collisions, procura no bucket e substituição não estão demonstradas**: era o que o `SkuMap` à mão ia mostrar. Pedidos os passos 2 a 4 outra vez. Não assumir "sabe explicar o HashMap por dentro" antes disso.
- Não se sabe se foi distração ou se não soube como representar os buckets. Perguntar antes de concluir.
- Quando um exercício proíbe uma API, o teste tem de o verificar: 15 verdes deram um sinal errado de "terminado".
- "O `put` substitui" (L31) ainda não é automático num caso de negócio. Voltar a perguntar.
- **Atualização (mesmo dia):** pediu que fosse eu a fazer a correção, "para eu ver". O `SkuMap` à mão fica como visto, não demonstrado.
