# Fase 5 deixada para trás sem teste; datas (L43) passadas à frente

Em 2026-12-26 o utilizador decidiu ignorar a correção que faltava na Lição 41, passar a Lição 43 (`java.time`) à frente e não fazer já o teste da fase 5.

**Evidence:**
- L43 sem quizzes, classificação ou código. Não disse se já conhecia o tema; antes, tinha dito que não o vira no outro curso (LR 0043).
- O `summariesOf` da L41 fica com a ordenação por texto (`A-10` antes da `A-9`) e com as cópias da lista antes da stream.
- Na fase 5, há código dele nas L35, L36, L37, L40 e L41. Não há nas L38, L39, L42 e L43.

**Implications:**
- `java.time` = **não verificado**. Volta com um caso real nas datas da base de dados (fase 7, `timestamptz`) e na adenda de fusos horários (fase 9). Nessa altura, a L43 serve de preparação.
- Continuam sem prova: "a stream não mexe na lista de origem" e o rollback com checked exceptions. Vão nos aquecimentos.
- Três testes de fase em atraso (3, 4 e 5). A entrevista simulada do fim da Etapa A precisa de saber o que está sólido: propor um só teste antes dela.
- O ritmo que quer é avançar para matéria nova. Manter as lições com um atalho para quem já conhece o tema.
