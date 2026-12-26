# Lição 34 fechada sem exercício; o utilizador passa para a fase 5 e o teste da fase 4 fica por fazer

Em 2026-12-24 o utilizador perguntou se em aplicações reais se usa o `Iterator` ou o for each, e a seguir pediu: "podemos saltar o exercício deste também e avançar para o próximo módulo".

**Evidence:**
- Leu a L34 com espírito crítico: a pergunta é sobre a utilidade real, não sobre a mecânica. Não reportou quizzes, classificação nem caderno, e não respondeu à pergunta de controlo do chat (que ciclo usar para somar e para remover).
- `exercicios/0034` ficou intacta (arquivada em `exercicios-passados/0034`).
- É a 5.ª lição fechada sem exercício (L19, L20, L28, L33, L34), e a 2.ª seguida.

**Implications:**
- `Iterator`, remoção num ciclo e defensive copies = **expostos, não verificados**. Collisions e procura no bucket continuam por demonstrar (LR 0037).
- O teste da fase 4 não foi recusado de forma explícita: "avançar para o próximo módulo" foi interpretado como adiá-lo. Não bloqueia a fase 5. Há agora **dois testes de fase em atraso** (3 e 4): propor juntá-los num só, curto, em vez de os deixar acumular.
- Os exercícios da fase 5 devem ser curtos (~10 min, um method) e com um problema de backend reconhecível. Se a L35 também ficar sem exercício, perguntar que formato prefere.
- Abrir cada tema com "onde é que isto se usa mesmo": é a pergunta que ele faz.
