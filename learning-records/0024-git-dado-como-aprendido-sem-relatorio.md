# Lição 19 (Git) dada como concluída pelo utilizador, sem relatório

Em 2026-12-18 o utilizador declarou a Lição 19 "concluída e aprendida" e pediu para avançar. Não houve relatório (aquecimento, quiz, drag and drop, Produto) nem correção do exercício.

**Evidence:**
- Fez o 1.º commit do repositório do curso (`c0590ee "Add everything up to lesson 0019"`, branch `main`, 220 ficheiros): mensagem no imperativo, como pedia a lição. Até aí o repositório não tinha commits.
- O exercício não foi feito como pedido: `exercicios/0019/loja` não tem `.gitignore` nem repositório próprio (está dentro do repositório do curso), e a pasta `exercicios/out/` entrou no commit. O desafio `portes` (bisect à mão no `git log`) não foi reportado.
- `exercicios/0019/portes` entrou no commit como repositório embutido (gitlink), porque tem o seu próprio `.git`.

**Implications:**
- Git conta como **exposto, não verificado**. Não assumir que sabe usar `diff --staged`, `restore` ou ler o `log` para achar um culpado. Perguntar Git nos aquecimentos das 2–3 lições seguintes (staging area, `diff` vs `diff --staged`, `.gitignore` depois do ficheiro já tracked) e na fase 6 (Git em equipa).
- O pedido de avançar sem relatório é uma decisão dele: respeitar, sem insistir. A partir daqui cada exercício pode terminar num commit (prática espaçada barata).
