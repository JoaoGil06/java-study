# Lição 23: as 3 perguntas, antes do código

Responde por escrito antes de escreveres código. Uma frase em cada alínea chega.
Depois, faz a tabela de trace do caso indicado, com uma coluna por parâmetro.

---

## Exercício A: `Category.levelOf(String target)`

- **1 · Base case:** que caso sei responder sem me chamar outra vez? Onde está, e o que devolvo aí? → Se eu for o target, devolvo o level.
- **2 · Smaller caller:** cada chamada fica mais perto do base case?
  - **2a** A quem pergunto, e o quê? → Pergunto ao filho se encontrou o target e em que level.
  - **2b** O que lhe tenho de passar que só as chamadas anteriores sabem? Com que valor começa? → Tenho de lhe passar o meu nível; começa no 1.
  - **2c** Chega sempre ao base case? → Tem de terminar, senão dá StackOverflowError. E termina: cada chamada desce um nível, a árvore é finita, e numa folha (`children` vazia) o `for` não corre e devolve 0.
- **3 · General case:** assumindo que a chamada me dá a resposta certa, a minha fica certa?
  - **3a** O que significa a resposta que recebo? → As respostas dos que estão depois de mim.
  - **3b** Pode não haver resposta? Como digo "não está aqui"? → Pode; devolvo 0.
  - **3c** Como combino as respostas? → Não preciso de combinar: basta um número.

Trace de `electronics.levelOf("Phones")` (uma linha por chamada ao method privado):

| Chamada | `this` | `level` | O que devolve |
|---|---|---|---|
| 1.ª | Electronics | | |
| | | | |

---

## Exercício B: `Category.hiddenInMenu(int menuLevels)`

- **1 · Base case:** que caso sei responder sem me chamar outra vez, e o que devolvo? → Uma folha (não tem filhos): devolve 1 se level > menuLevels (está escondida), senão 0.
- **2 · Smaller caller:** a quem me chamo, com o quê, e porque é que fica mais perto do base case? → Chamo os meus filhos, com level + 1.
- **3 · General case:** se a chamada me der a resposta certa, como chego à minha? → Somo as respostas dos filhos e junto-me a mim: + 1 se eu estiver escondido (level > menuLevels), senão + 0.

Trace de `computers.hiddenInMenu(1)`:

| Chamada | `this` | `menuLevels` | `level` | O que devolve |
|---|---|---|---|---|
| 1.ª | Computers | | | |
| | | | | |

---

## Exercício C: `Breadcrumbs.levelOf(CategoryRow[] rows, int id)`

- **1 · Base case:** que caso sei responder sem me chamar outra vez, e o que devolvo? →
- **2 · Smaller caller:** a quem me chamo, com o quê, e porque é que fica mais perto do base case? →
- **3 · General case:** se a chamada me der a resposta certa, como chego à minha? →

Trace com as linhas corrompidas do `Main`, pedido o id 3 (decide tu as colunas: uma por parâmetro):

| Chamada | | | | O que acontece |
|---|---|---|---|---|
| 1.ª | | | | |
| | | | | |
