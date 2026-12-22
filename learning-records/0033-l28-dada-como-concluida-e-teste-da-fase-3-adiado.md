# Lição 28 dada como concluída sem relatório; o teste da fase 3 fica para depois do reforço de recursão

Em 2026-12-22 o utilizador deu a L28 (`equals` e `hashCode`: o contrato) como concluída, sem relatório e sem entregar o exercício (`exercicios/0028`, arquivado em `exercicios-passados/0028` intacto). Pediu também para adiar o teste da fase 3: "o teste vou fazer quando fizer a recursão em condições". E pediu para avançar para a fase 4.

**Implications:**
- `equals`/`hashCode` contam como **expostos, não verificados**. O que mais importa verificar, porque a fase 4 assenta nisso: (1) `equals(Customer)` é um overload e não reescreve nada; (2) sem `hashCode`, um `HashSet` guarda duplicados; (3) um field que muda no `hashCode` deixa o object perdido na gaveta. Perguntar no aquecimento da L29 (já lá está: List vs HashSet sem `hashCode`) e voltar a perguntar na lição do `HashMap` por dentro, onde o tema regressa.
- **O teste da fase 3 fica adiado, sem data.** Faz-se depois de ele voltar aos reforços de recursão (L26, depois o C da L23), e cobre a fase 3 toda, com a recursão incluída. Até lá, a fase 4 avança. Não bloquear lições por causa disto.
- Os pontos fracos da LR 0032 continuam ativos e passam para os aquecimentos da fase 4: overflow (o tipo da conta vem dos operandos), reatribuir um parâmetro vs mudar o object, overload decidido em compile time. Os três estão no aquecimento da L29, com contextos novos.
- É a 3.ª lição fechada sem exercício (L19, L20, L28). Até agora não parece desinteresse: nas L24, L25 e L27 entregou exercícios completos. Parece mais uma questão de ritmo, porque está a fechar a fase. Se a L29 também ficar sem exercício, perguntar se prefere exercícios mais curtos.
