# Methods e call stack: percebidos com a animação; voltou o desvio da especificação

O utilizador concluiu a Lição 5: 6/6 no quiz (aquecimento incluído), desenho da call stack no caderno confirmado com a animação. Ficou confuso com a call stack apenas com o diagrama estático e não sabia o que era uma thread (o termo tinha sido usado sem definição). Depois da animação passo a passo (`assets/stack-sim.js`) e da secção sobre threads, acertou tudo.

**Evidence**: `exercicios/0005/Installments.java` e `OrderSummary.java`, executados pelo agente (2026-12-03). `printInstallments(amount, count)` está correto e a soma bate certo nos três casos; extraiu `int count = 3` no `main` para não repetir o valor. Resposta à pergunta de Produto: chamaria `shippingFor` no carrinho e na fatura, e na página de produto conforme o design; para a Black Friday, acrescentaria um `boolean isBlackFriday` à signature.

**Implications**:
- **O desvio da especificação voltou (4.ª vez):** faltam os dois espaços de indentação nas linhas das prestações. Além disso, o `OrderSummary.java` é o programa da animação (75.00 + "Done") e não o exercício pedido (os quatro totais, três linhas cada, com linha em branco). Na Lição 4, com a tabela de saída, a saída saiu perfeita; aqui a especificação era um bloco de texto. Hipótese: copia o programa visível mais próximo e compara a "olho". Reforça a motivação para testes automáticos (fase 6). Até lá, sugerir comparar a saída com uma ferramenta (ex.: `fc` ou um diff) em vez de a olho.
- **Flag argument:** a solução `boolean isBlackFriday` funciona, mas cada campanha nova obrigaria a mais um boolean e mais um `if`. Explicada a alternativa: passar o limite como parâmetro (`shippingFor(total, freeShippingAbove)`), testada no JDK. Fonte: Martin Fowler, *FlagArgument*. Retomar na fase 13 (design) e 14 (Strategy).
- O raciocínio de Produto sobre onde mostrar os portes é sólido (pensa nos ecrãs e no percurso do cliente).
- Animações passo a passo resultam muito bem com este utilizador (preferência registada em NOTES.md e SKILL.md).

**Atualização (2026-12-03)**: corrigiu os dois desvios quando foram apontados. `Installments.java` com os dois espaços de indentação e `OrderSummary.java` com os quatro totais e a linha em branco: ambas as saídas conformes caractere a caractere (verificado pelo agente). Corrige depressa quando o desvio é apontado; o problema está na verificação antes de entregar, não na capacidade.
