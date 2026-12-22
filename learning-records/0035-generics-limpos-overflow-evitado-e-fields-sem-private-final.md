# Generics limpos e overflow evitado com long; fields da Page sem private/final

Em 2026-12-22 o utilizador reportou a Lição 30 (generics, type erasure e `var`): quizzes e drag and drop todos certos, exercício terminado, respondeu à pergunta de Produto.

**Evidence:**
- Exercício `exercicios/0030`: 13/13 testes, `Main` exato, Parte A sem avisos nem casts, **25/25 casos escondidos** à 1.ª.
- Overflow: `long start = (long) pageNumber * pageSize`, com o cast antes da multiplicação. A pergunta B do enunciado tinha acabado de lembrar o tema, por isso não é prova de que o veja sozinho.
- O `items()` percorre só a página, não a lista toda; o `hasNext()` reutiliza o `totalPages()`. As 3 validações estão todas feitas.
- Revisão à mão: `allItems` ficou sem `private` e os 3 fields sem `final`. A `Page` guarda a reference da lista de quem a chamou (não era pedido): se essa lista mudar depois, a página muda.
- Produto: há limite e é a API que o impõe, porque o pedido ficaria demasiado pesado. Certo. Faltou quem escolhe o número (produto + equipa técnica) e o risco de abuso. A razão "a carga fica do nosso lado, o que está errado" precisa de ajuste: paginar é mesmo trabalho do backend; o problema é a carga sem limite.
- Os enunciados precisaram de duas reescritas; com um passo por method, acabou sem mais dúvidas.

**Implications:**
- Pode avançar para `Map` e `Set` na prática.
- Overflow (LR 0032): melhor, mas voltar a testar sem pista.
- `private final` por omissão nos fields: relembrar na próxima revisão de código.
- A reference partilhada da `Page` é um bom exemplo de abertura para a lição de immutable collections e defensive copies, junto com final ≠ immutable (LR 0034).
- Manter o formato de enunciado por passos.
