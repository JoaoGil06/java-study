# Lição 11: static/final percebidos; `isAtLeast` invertido passa despercebido; static method sem `this` falhou no quiz

Lição 11 reportada em 2026-12-11. Quiz: errou só a pergunta 2 do quiz final. Drag and drop: resultado não reportado.

**Evidence**: reportado pelo utilizador. O agente correu `exercicios/0011/` no JDK 25 com os casos extra anunciados no enunciado (EURO, null, 0.125, times(0), times(-2), isAtLeast nos dois sentidos, USD em shippingFor/withVat).

- **Quiz 2 errado:** `static boolean isEmpty() { return balance.signum() == 0; }` no GiftCard. A resposta certa era o erro de compilação `non-static variable balance cannot be referenced from a static context`. Um static method não tem `this`, logo não há saldo de nenhum cartão para ler. Já estava previsto para o aquecimento da L12.
- **Comparador sem ✓:** a mensagem diz `EUR VS USD`, o pedido era `EUR vs USD`. Disse "terminei" sem o ✓ (padrão já registado: "feito = comparador com ✓").
- **`isAtLeast` invertido:** `other.amount.compareTo(amount) >= 0` responde "o outro é ≥ a mim". 60 isAtLeast 50 → false; 40 isAtLeast 50 → true. O `main` não o exercita, porque o `shippingFor` não o usa. **3.ª evidência** do padrão de LR 0010/0013 (código que só está certo nos casos do enunciado).
- **Validação da moeda duplicada:** o `shippingFor` repete a verificação à mão (com `"EUR"` literal) em vez de usar `subtotal.isAtLeast(FREE_SHIPPING_THRESHOLD)`. Talvez tenha sido por isso que o bug do `isAtLeast` não apareceu.
- **`currency.length() < 3`:** `"EURO"` é aceite.
- **`withVat` com USD lança exception:** soma `new Money(vat, "EUR")` ao valor líquido. O enunciado pedia "na mesma moeda". O arredondamento (IVA arredondado à parte e depois somado) dá sempre o mesmo resultado a 23%, porque o líquido tem 2 casas.
- **Pequenos:** `VAT_RATE` público (pedido `private`) e escrito `"00.23"`. As constantes do Pricing usam `new Money(..., "EUR")` em vez de `Money.euros(...)`/`Money.EUR`, precisamente o que a lição queria eliminar.
- **Certo:** compact constructor com HALF_EVEN (0.125 → 0.12), null, `times(0)`, `times(-2)` com a mensagem exata, static factory, `ZERO_EUR`, constructor private, limiar inclusivo.
- **Pergunta de Produto (Black Friday): boa direção.** O valor sai do código para um sítio que o negócio consegue mudar (configuração num CMS/backoffice, ou feature flag). Ficou por dizer:
  - porque é que o `static final` não serve: fica fixo no código, e mudá-lo exige alterar o código e fazer deploy;
  - os 3 dias: guardar **início e fim** da campanha, para ligar e desligar sozinho (sem alguém a mudar o valor à meia-noite);
  - quem muda e com que limites: o Marketing, no backoffice, com validação (nada de limiar negativo) e registo de quem mudou (audit trail, como na L10);
  - feature flag vs regra de negócio: uma flag liga ou desliga uma funcionalidade. Um limiar com valor e datas é melhor numa regra de preços/campanha na BD (fase 7).

**Implications**:
- Pedir correções (`vs`, `!= 3`, `isAtLeast`, `withVat` na moeda do valor, reutilizar `isAtLeast` no `shippingFor`, constantes com `Money.euros`).
- O padrão "passa nos casos do enunciado" já tem 3 evidências: na L12, pedir que o `main` inclua os casos de teste próprios, e reforçar até ao JUnit (fase 6).
- Static vs instância: incluir no aquecimento da L12 (já previsto) e da L13.
- Configuração vs constante: retomar na fase 7 (BD) e na fase 21 (feature flags), com o exemplo da Black Friday.

**Atualização (2026-12-11): Lição 11 fechada.** Drag and drop: tudo certo. Duas rondas de correções. Verificado pelo agente: saída igual à especificação (`vs`), `EURO` rejeitado, `isAtLeast` certo nos dois sentidos e no limiar, `shippingFor` reutiliza o `isAtLeast` (verificação da moeda num só sítio), `withVat` na moeda do valor (10 USD → 12.30 USD). Ficou por fazer (não bloqueia): as constantes usam `new Money(new BigDecimal(...), Money.EUR)` em vez de `Money.euros(...)`, `"00.23"`, e o `main` continua sem casos de teste próprios. Na 1.ª ronda disse "terminei" sem ✓ e corrigiu `vs` só num dos dois sítios: ainda não corre o comparador antes de reportar.
