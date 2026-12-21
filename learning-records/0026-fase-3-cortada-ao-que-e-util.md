# A fase 3 foi cortada ao que um backend júnior usa: o "por baixo do capô" passa a ter um filtro de utilidade

Em 2026-12-18, com a L21 (class loading e `javap`) aberta, o utilizador disse que não via o sentido de aprender class loading e `javap` "pelo menos para já", e perguntou o que é realmente útil na fase 3. Isto responde à pergunta que a LR 0025 deixou pendente: o que o trava é sobretudo a **utilidade percebida**, não só o tamanho das lições. O princípio "cada abstração com o que faz por baixo" (NOTES) continua, mas com um filtro.

**Implications:**
- Um tema "por baixo do capô" só é lição na Etapa A se explicar um bug, uma decisão ou uma pergunta de entrevista que um backend júnior/intermédio vai encontrar. Caso contrário, passa a adenda ou vai para a fase 30 (JVM a fundo). Cada lição abre com "onde é que isto te morde".
- L21 passa a adenda opcional: não conta como base nas lições seguintes, nem nos aquecimentos, nem no teste da fase 3. Os erros `ClassNotFoundException`/`NoClassDefFoundError`/`ExceptionInInitializerError` voltam a ser ensinados de raiz onde aparecem (fases 6, 7 e 9).
- JIT passa para a fase 30. Pass-by-value passa a ser uma secção da lição de object lifecycle. Wrappers continuam a ter lição própria por recomendação minha; se o utilizador contestar, passam a adenda sem discussão.
- Se ele voltar a não ver utilidade num tema, isso é sinal para rever o plano com ele, não para insistir.
