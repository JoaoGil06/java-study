# Java + Spring Backend Resources

Fontes de confiança do curso, agrupadas pela parte do mapa onde se usam. Cada lição recomenda uma fonte principal daqui. Os números de fase seguem `reference/mapa-do-curso.html` (34 fases e uma ponte de ferramentas entre a 2 e a 3; revisto em 2026-12-14).

## Knowledge

### Linguagem Java (Etapa A, fases 1–5)

- [dev.java/learn — Oracle (oficial)](https://dev.java/learn/)
  Tutoriais oficiais e atualizados da linguagem ("Your First Steps", Language Basics, OO, Generics, Exceptions). Usar para: qualquer fundamento da linguagem. Preferir ao antigo Oracle Java Tutorials (escrito para o JDK 8).
- [JEP 512: Compact Source Files and Instance Main Methods — OpenJDK](https://openjdk.org/jeps/512) · [guia da Oracle (JDK 25)](https://docs.oracle.com/en/java/javase/25/language/compact-source-files-and-instance-main-methods.html)
  O `void main()` sem class e o `IO.println`, definitivos no JDK 25; só estes ficheiros importam `java.base` sozinhos. Usar para: programas curtos de estudo.
- [JEP 458: Launch Multi-File Source-Code Programs](https://openjdk.org/jeps/458)
  `java Main.java` encontra as outras classes da pasta (JDK 22+), também em packages (`shop/payments/`), mas só compila as que o programa usa (verificado no JDK 25). Usar para: exercícios com vários ficheiros, desde a Lição 10; Lição 16.
- [The Java Language Specification, SE 25 — Oracle](https://docs.oracle.com/javase/specs/jls/se25/html/index.html)
  Fonte oficial da linguagem. Usar para: confirmar regras exatas (cap. 10 arrays, §4.12.5 default values, e as secções citadas abaixo).
- [The Java Virtual Machine Specification, SE 25, cap. 2 — Oracle](https://docs.oracle.com/javase/specs/jvms/se25/html/jvms-2.html)
  Threads, stacks e frames (§2.5.2, §2.6), heap (§2.5.3). Usar para: Lições 5–6 e fase 3 (memória e JVM).
- [Princeton IntroCS, 2.3 Recursion — Sedgewick e Wayne](https://introcs.cs.princeton.edu/java/23recursion/)
  Base case, reduction step, convergência, a ligação à indução matemática e os "Pitfalls of recursion" (sem base case, sem convergência, memória excessiva → `StackOverflowError`). Exemplos matemáticos. Fonte principal da Lição 22.
- [Three-question method: UAH, "Recursion" (R. Coleman)](https://www.cs.uah.edu/~rcoleman/Common/Basics/Recursion.html) · [slides de Fordham, CISC 2200, "Programming with Recursion", slide 16 (PDF)](https://storm.cis.fordham.edu/~yli/documents/CISC2200Fall21/Recursive_7.pdf)
  As 3 perguntas clássicas para verificar uma solução recursiva: Base-Case, Smaller-Caller e General-Case Question ("Assuming each recursive call works correctly, does the whole function work correctly?"). Nenhuma das duas páginas diz de que livro vem o método. Usar para: Lições 22 e 23 (as 3 perguntas, com alíneas).
- [Problem Solving with Algorithms and Data Structures, 4.4 "The Three Laws of Recursion" (Miller e Ranum)](https://www.openbookproject.net/books/pythonds/Recursion/TheThreeLawsofRecursion.html)
  As mesmas 3 ideias como "leis": ter base case, mudar de estado em direção a ele, chamar-se a si próprio. Exemplos em Python. Usar para: Lição 23, como 2.ª formulação.
- [Problem Solving with Algorithms and Data Structures, 4.3 "Calculating the Sum of a List of Numbers" (Miller e Ranum)](https://www.openbookproject.net/books/pythonds/Recursion/pythondsCalculatingtheSumofaListofNumbers.html)
  A soma de uma lista como *listSum = first + listSum(rest)*, com os parênteses a fechar de dentro para fora. Uma página, em Python. Verificada (HTTP 200, título) em 2026-12-21. Fonte principal da Lição 26 (recursão em linha reta).
- [Oracle Java Tutorial: "Passing Information to a Method or a Constructor"](https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html)
  Primitives e references passam "by value"; o exemplo `moveCircle`. Verificado em 2026-12-21. Fonte principal da Lição 24.
- [Jon Skeet, "Parameter passing in Java"](https://jonskeet.uk/java/passing.html)
  "Everything in Java is passed by value", com a análise formal de Dale King. Usar para: a pergunta de entrevista "pass-by-reference?".
- [JLS §8.4.1 (parâmetros)](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.4.1) · [§4.3.1 (references)](https://docs.oracle.com/javase/specs/jls/se25/html/jls-4.html#jls-4.3.1) · [§12.6.1 (reachable/unreachable)](https://docs.oracle.com/javase/specs/jls/se25/html/jls-12.html#jls-12.6.1)
  Definições formais da Lição 24; a de §12.6.1 é a base da lição do GC.
- [Oracle, HotSpot GC Tuning Guide (JDK 25): "Garbage Collector Implementation"](https://docs.oracle.com/en/java/javase/25/gctuning/garbage-collector-implementation.html) · ["Ergonomics"](https://docs.oracle.com/en/java/javase/25/gctuning/ergonomics.html) · ["Troubleshoot Memory Leaks"](https://docs.oracle.com/en/java/javase/25/troubleshoot/troubleshooting-memory-leaks.html)
  Definição de lixo, weak generational hypothesis, minor/major collection; G1 por omissão em máquinas com ≥2 processadores e ≥1792 MB, heap máximo 1/4 da RAM; "Java heap space" pode ser heap pequeno ou leak ("unintentionally holding references... the Java language equivalent of a memory leak"), `-XX:+HeapDumpOnOutOfMemoryError`. Verificado em 2026-12-21. Fonte principal da Lição 25.
- [Javadoc `StackOverflowError`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/StackOverflowError.html) · [`Error`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Error.html) · [comando `java` (`-Xss`)](https://docs.oracle.com/en/java/javase/25/docs/specs/man/java.html)
  "recurses too deeply"; um `Error` é algo que "a reasonable application should not try to catch"; tamanho da stack por plataforma (Windows: "depends on virtual memory"; medido no JDK 25 deste PC: ~22 000 chamadas de um method simples). Usar para: Lição 22.
- [README do jackson-core (limites de processamento)](https://github.com/FasterXML/jackson-core/blob/2.16/README.md)
  Profundidade máxima de escrita: 1000 níveis por omissão, desde a 2.16. Usar para: fase 10 (entities com relações nos dois sentidos em JSON); citado de passagem na Lição 22.
- [Java Tutorials: The catch Blocks](https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html) · [The finally Block](https://docs.oracle.com/javase/tutorial/essential/exceptions/finally.html) · [Chained Exceptions](https://docs.oracle.com/javase/tutorial/essential/exceptions/chained.html)
  Escritos para o JDK 8; o essencial não mudou. Verificados em 2026-12-24. Fonte principal da Lição 35.
- [JLS §11.3: Run-Time Handling of an Exception](https://docs.oracle.com/javase/specs/jls/se25/html/jls-11.html#jls-11.3) · [§14.20.2: try-finally](https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html#jls-14.20.2)
  A procura do `catch` pela call stack; o `finally` que descarta a exception. Usar para: Lição 35.
- [Java Tutorials: Unchecked Exceptions — The Controversy](https://docs.oracle.com/javase/tutorial/essential/exceptions/runtime.html) · [JLS §11.1.1](https://docs.oracle.com/javase/specs/jls/se25/html/jls-11.html#jls-11.1.1)
  Quando usar checked ou unchecked; a definição exata. Verificados em 2026-12-24. Fonte principal da Lição 36.
- [Spring Framework: Rolling Back a Declarative Transaction](https://docs.spring.io/spring-framework/reference/data-access/transaction/declarative/rolling-back.html)
  Rollback por omissão só com unchecked (e `Error`). Usar para: Lição 36 e transações na fase 10.
- [Java Tutorials: The try-with-resources Statement](https://docs.oracle.com/javase/tutorial/essential/exceptions/tryResourceClose.html) · [JLS §14.20.3](https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html#jls-14.20.3) · [Javadoc de `AutoCloseable`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/AutoCloseable.html)
  Ordem inversa, fecho antes do `catch`, suppressed; `close()` idempotente recomendado. Verificados em 2026-12-24. Fonte principal da Lição 37.
- [HikariCP: configuração](https://github.com/brettwooldridge/HikariCP#gear-configuration-knobs-baby)
  `maximumPoolSize` 10 e `connectionTimeout` 30 s por omissão; `leakDetectionThreshold` regista ligações por devolver. Usar para: Lição 37 e fase 7.
- [Stripe: Decline codes](https://docs.stripe.com/declines/codes)
  Que motivos se dizem ao cliente: `expired_card` sim ("use another card"); `lost_card`, `stolen_card` e `fraudulent` como recusa genérica. Usar para: pagamentos (Produto da Lição 36).
- [dev.java: Control Flow Statements](https://dev.java/learn/language/constructs/basics/controlling-flow/)
  `if`, `for`, `while`, `switch`. Usar para: Lição 4 e o reforço da ponte (`while`, `do-while`, `break`, `continue`).
- [JLS §15.23: Conditional-And Operator &&](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.23) · [§14.12: The while Statement](https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html#jls-14.12)
  A regra exata do short-circuit: o lado direito só é avaliado se for preciso (o `||` está no §15.24). Usar para: o reforço da ponte e a caixa sobre o `||` da Lição 14.
- [dev.java: Defining Methods](https://dev.java/learn/language/oop/classes-objects/defining-methods/)
  As componentes de uma declaração de method e a signature. Usar para: Lição 5 e Lição 15 (overloading).
- [dev.java: Creating Arrays in Your Programs](https://dev.java/learn/language/constructs/basics/arrays/)
  Tutorial oficial de arrays. Usar para: Lição 6.
- [dev.java: Strings](https://dev.java/learn/language/constructs/numbers-strings/strings/)
  Criar, concatenar, formatar e comparar texto. Usar para: Lição 7. Não cobre `formatted()` nem contrasta `==` com `equals`.
- [JLS §15.18.1: String Concatenation Operator +](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.18.1)
  Regra exata do `+` (associatividade à esquerda, conversão para String). Usar para: Lição 7.
- [Javadoc `java.lang.String`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/String.html) · [`java.util.Formatter` (sintaxe)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Formatter.html#syntax)
  Referência dos methods e dos moldes de formatação. Usar para: sempre que precisar de um method de String.
- [JLS §5.1: Kinds of Conversion (widening §5.1.2, narrowing §5.1.3)](https://docs.oracle.com/javase/specs/jls/se25/html/jls-5.html#jls-5.1.2)
  Regras oficiais de type casting; o §5.1.7 tem o boxing (e a cache de −128 a 127). Usar para: Lição 8 e fase 3 (wrapper classes e autoboxing: [§5.1.7](https://docs.oracle.com/javase/specs/jls/se25/html/jls-5.html#jls-5.1.7)).
- [dev.java: Creating Primitive Type Variables](https://dev.java/learn/language/constructs/basics/primitive-types/)
  Os oito tipos primitivos, tamanhos e literais. Usar para: Lição 8.
- [Javadoc `java.math.BigDecimal` (JDK 25)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/math/BigDecimal.html)
  `equals` compara valor e scale; `compareTo` só o valor. Usar para: sempre que houver dinheiro (fonte principal da Lição 2).
- [Javadoc `java.math.RoundingMode` (JDK 25)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/math/RoundingMode.html)
  Tabela com todos os modos aplicados aos mesmos números. Usar para: Lição 3 e qualquer arredondamento.
- [Stripe: Currencies](https://docs.stripe.com/currencies)
  Dinheiro guardado como inteiro na menor unidade da moeda (1099 = 10,99). Usar para: Lição 8 e fase 7 (modelar dinheiro na BD).
- [JLS §8.10 Record Classes](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.10) · [dev.java: Records](https://dev.java/learn/records/)
  Definição oficial (membros gerados §8.10.3, compact constructor §8.10.4.2) e o tutorial. Usar para: Lição 9.
- [JLS §6.6.1: Determining Accessibility](https://docs.oracle.com/javase/specs/jls/se25/html/jls-6.html#jls-6.6.1)
  Regra exata do `private` (acesso permitido dentro da class de topo). Usar para: Lição 10 e Lição 16 (access modifiers).
- [Oracle Tutorial: JavaBeans Properties](https://docs.oracle.com/javase/tutorial/javabeans/writing/properties.html)
  Convenção getX/isX/setX (página do JDK 8; a convenção não mudou). Usar para: Lição 10.
- [Java Tutorials: Understanding Class Members](https://docs.oracle.com/javase/tutorial/java/javaOO/classvars.html)
  Static fields, static methods e constantes. Usar para: Lição 11.
- [Java Tutorials: Enum Types](https://docs.oracle.com/javase/tutorial/java/javaOO/enum.html) · [JLS §8.9 Enum Classes](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.9)
  Enums com fields e constructor; a regra exata. Usar para: Lição 12.
- [JLS §15.28 Switch Expressions](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.28)
  Exaustividade e ausência de fall-through. Usar para: Lições 12 e 13.
- [Java Tutorials: Interfaces](https://docs.oracle.com/javase/tutorial/java/IandI/createinterface.html) · [Default Methods](https://docs.oracle.com/javase/tutorial/java/IandI/defaultmethods.html)
  Definir e implementar interfaces (JDK 8: sem sealed). Usar para: Lição 13.
- [JEP 409: Sealed Classes](https://openjdk.org/jeps/409) · [JEP 441: Pattern Matching for switch](https://openjdk.org/jeps/441)
  Hierarquias fechadas e o switch por tipo. Usar para: Lição 13.
- [JLS §15.12.4.4: Locate Method to Invoke](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.12.4.4)
  A regra do dynamic dispatch. Usar para: Lições 13 e 15.
- [Java Tutorials: Inheritance](https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html) · [Using the Keyword super](https://docs.oracle.com/javase/tutorial/java/IandI/super.html)
  `extends`, overriding e hiding, `super`, abstract classes (JDK 8). Usar para: Lições 14 e 15.
- [JLS §8.4.8.3: Requirements in Overriding and Hiding](https://docs.oracle.com/javase/specs/jls/se25/html/jls-8.html#jls-8.4.8.3)
  As regras de um override: acesso igual ou mais largo (`protected` → `protected` ou `public`), tipo de retorno, exceptions. Usar para: Lição 15.
- [Java Tutorials: Overriding and Hiding Methods](https://docs.oracle.com/javase/tutorial/java/IandI/override.html) · [Defining Methods (parte "Overloading Methods")](https://docs.oracle.com/javase/tutorial/java/javaOO/methods.html)
  Override vs hiding de `static`, covariant return type, `@Override`; a method signature (nome + tipos dos parâmetros) e os overloads (JDK 8). Fonte principal da Lição 15.
- [JLS §15.12: Method Invocation Expressions](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.12) · [JVMS §5.4.6: Method Selection](https://docs.oracle.com/javase/specs/jvms/se25/html/jvms-5.html#jvms-5.4.6)
  Os três passos do compiler (§15.12.1–3, o "most specific method" em §15.12.2.5) e a procura do corpo em runtime pela JVM (`invokevirtual`). Usar para: Lição 15 (static vs dynamic binding).
- [Liskov & Wing (1994): A Behavioral Notion of Subtyping (PDF)](https://www.cs.cmu.edu/~wing/publications/LiskovWing94.pdf) · [Wikipedia: Liskov substitution principle](https://en.wikipedia.org/wiki/Liskov_substitution_principle)
  O artigo original (PDF digitalizado, sem texto pesquisável) e um resumo com as regras de preconditions, postconditions e invariants. Usar para: Lição 15 e fase 13 (SOLID).
- [Javadoc `java.util.Optional` (JDK 25)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Optional.html) · [Tony Hoare: Null References, The Billion Dollar Mistake (QCon 2009)](https://www.infoq.com/presentations/Null-References-The-Billion-Dollar-Mistake-Tony-Hoare/)
  O `Optional` como tipo de retorno quando "sem resultado" é uma resposta legítima; o inventor do null sobre o custo dele. Fonte principal da Lição 38. Verificados em 2026-12-24.
- [Spring Data JPA: Null Handling of Repository Methods](https://docs.spring.io/spring-data/jpa/reference/repositories/null-handling.html)
  Os methods que devolvem um só object podem usar `Optional`; coleções vazias em vez de `null`. Usar para: Lição 38 e fase 10.
- [Java Tutorials: Lambda Expressions](https://docs.oracle.com/javase/tutorial/java/javaOO/lambdaexpressions.html) · [Javadoc `java.util.function` (JDK 25)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/function/package-summary.html) · [JLS §15.27.2: Lambda Body](https://docs.oracle.com/javase/specs/jls/se25/html/jls-15.html#jls-15.27.2)
  Da class com nome à lambda, em 9 abordagens (JDK 8); as functional interfaces do JDK; a regra das variáveis effectively final e o porquê (concorrência). Fonte principal da Lição 39. Verificados em 2026-12-26.
- [Spring: Building REST services](https://spring.io/guides/tutorials/rest)
  Tutorial oficial; usa `findById(id).orElseThrow(() -> new EmployeeNotFoundException(id))`. Usar para: Lição 39 e fase 9.
- [Java Tutorials: Object Ordering](https://docs.oracle.com/javase/tutorial/collections/interfaces/order.html) · [Javadoc `Comparator` (JDK 25)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Comparator.html) · [Java Tutorials: Method References](https://docs.oracle.com/javase/tutorial/java/javaOO/methodreferences.html)
  `Comparable` vs `Comparator` e natural ordering (anterior às lambdas); `comparing`, `thenComparing`, `reversed`; `Order::total`. Fonte principal da Lição 40. Verificados em 2026-12-26.
- [Javadoc `java.util.stream` (JDK 25)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/stream/package-summary.html) · [Javadoc `Stream`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/stream/Stream.html)
  Intermediate vs terminal, lazy, uma stream só se usa uma vez, `sorted` precisa de todos; o `toList()` devolve uma lista unmodifiable. Fonte principal da Lição 41. Verificados em 2026-12-26.
- [Spring Data: Defining Query Methods (Sort)](https://docs.spring.io/spring-data/commons/reference/repositories/query-methods-details.html)
  `Sort.by(…).ascending().and(…)`, a mesma ideia do `thenComparing` feita na base de dados. Usar para: Lição 40 e fase 10.
- [JEP 513: Flexible Constructor Bodies](https://openjdk.org/jeps/513)
  Código antes do `super(...)`, definitivo no JDK 25. Usar para: Lição 14.
- [Java Tutorials: Nested Classes](https://docs.oracle.com/javase/tutorial/java/javaOO/nested.html)
  Static nested, inner, local e anonymous classes (página do JDK 8). Usar para: Lição 16 e fase 5 (as anonymous classes antes das lambdas).
- [Java Tutorials: Controlling Access to Members of a Class](https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html) · [Creating and Using Packages](https://docs.oracle.com/javase/tutorial/java/package/packages.html) · [Naming a Package](https://docs.oracle.com/javase/tutorial/java/package/namingpkgs.html)
  A tabela dos 4 níveis de acesso e a regra "the most restrictive access level that makes sense"; o que é um package; domínio invertido e minúsculas (JDK 8, sem modules). Fonte principal da Lição 16.
- [JLS §7: Packages and Modules](https://docs.oracle.com/javase/specs/jls/se25/html/jls-7.html) · [JLS §6.6: Access Control](https://docs.oracle.com/javase/specs/jls/se25/html/jls-6.html#jls-6.6)
  Hierarquia dos nomes sem significado (§7.1), imports implícitos do `java.lang` e do `java.base` nos compact source files (§7.3), unnamed packages (§7.4.2); o `private` ao nível da class de topo (§6.6.1) e o `protected` só no próprio object (§6.6.2). Usar para: Lição 16.
- [JEP 511: Module Import Declarations](https://openjdk.org/jeps/511) · [JEP 261: Module System](https://openjdk.org/jeps/261)
  `import module java.base;` (definitivo no JDK 25); os modules do Java 9 (`requires`, `exports`, strong encapsulation). O openjdk.org recusa pedidos automáticos: citar sem aspas, e confirmar o comportamento no JDK. Usar para: Lição 16; modules a fundo só se um projeto os pedir.
- [Java Tutorials: Wildcards](https://docs.oracle.com/javase/tutorial/java/generics/wildcards.html)
  Introdução a `?`, `? extends` e `? super`; as páginas seguintes da secção dão as regras de uso. Usar para: adenda da fase 12 (wildcards e generic methods).
- [Javadoc `java.util.List`: Unmodifiable Lists](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/List.html#unmodifiable)
  `List.of` e `List.copyOf` criam listas imutáveis. Usar para: fase 4 (coleções immutable e defensive copies).
- [Livro: _Effective Java_, 3.ª ed. — Joshua Bloch](https://www.oreilly.com/library/view/effective-java-3rd/9780134686097/)
  90 itens de boas práticas (até Java 9; os princípios valem). Usar para: fases 2–5 e 13.
- [Javadoc `Object.equals` e `Object.hashCode` (Java 25)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Object.html#equals(java.lang.Object))
  O contrato oficial: as 5 regras do `equals` e as 3 do `hashCode` (citado a partir do `src.zip` do JDK 25). Usar para: Lição 28 (fonte principal); fase 4 (HashMap, Set).
- [Oracle Java Tutorials: List Implementations](https://docs.oracle.com/javase/tutorial/collections/implementations/list.html) · [Javadoc `ArrayList` (JDK 25)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ArrayList.html) · [Javadoc `ArrayDeque`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/ArrayDeque.html)
  ArrayList vs LinkedList ("ArrayList is usually faster"), capacity, custo de cada operação (constant, amortized, linear); ArrayDeque para filas. O crescimento 1,5× vem do `ArrayList.grow` no `src.zip`. Usar para: Lição 29 (fonte principal).
- [Java Tutorials: Generics](https://docs.oracle.com/javase/tutorial/java/generics/index.html) (páginas Why Use Generics?, Generic Types, Raw Types, Type Erasure) · [JEP 286: var](https://openjdk.org/jeps/286) · [OpenJDK: LVTI Style Guidelines](https://openjdk.org/projects/amber/guides/lvti-style-guide)
  Porquê generics, raw types, erasure; regras e boas práticas do `var` (G3, G6). Usar para: Lição 30 (fonte principal).
- Java Tutorials: [The Map Interface](https://docs.oracle.com/javase/tutorial/collections/interfaces/map.html) · [The Set Interface](https://docs.oracle.com/javase/tutorial/collections/interfaces/set.html) · Javadoc [`Map`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Map.html), [`HashMap`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/HashMap.html), [`LinkedHashMap`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/LinkedHashMap.html)
  Definições, ordem de cada implementação, o que devolvem `put`/`get`/`add`. Usar para: Lição 31 (fonte principal: Map).
- [Princeton, _Algorithms_ 4.ª ed., 1.4 Analysis of Algorithms](https://algs4.cs.princeton.edu/14analysis/)
  Order of growth e notação Big-O, com medições. Usar para: Lição 29 e toda a fase 4.
- [Princeton, _Algorithms_ 4.ª ed., 3.4 Hash Tables](https://algs4.cs.princeton.edu/34hash/) · [código do `HashMap` (JDK 25)](https://github.com/openjdk/jdk/blob/jdk-25%2B36/src/java.base/share/classes/java/util/HashMap.java)
  Hash functions, collisions e separate chaining; no código, a mistura dos bits, 16 buckets e load factor 0,75. Usar para: Lição 32 (fonte principal: Princeton).
- [`java.time` (JDK 25)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/time/package-summary.html)
  `Instant`, `LocalDateTime`, `ZonedDateTime`. Usar para: fase 5 (datas) e adenda da fase 9 (fusos horários).
- [dev.java: Annotations](https://dev.java/learn/annotations/) · [Reflection](https://dev.java/learn/reflection/) · [Javadoc `java.lang.reflect.Proxy`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/reflect/Proxy.html)
  Declarar e ler annotations; como um framework inspeciona as tuas classes; o dynamic proxy. Usar para: fase 9 (lição de annotations e reflection, e a AOP).
- [JEP 400: UTF-8 by Default](https://openjdk.org/jeps/400)
  O charset por omissão é UTF-8 desde o JDK 18. Usar para: fase 8 (encoding).
- [Javadoc `java.lang.Thread` (JDK 25)](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/Thread.html) · [JEP 444: Virtual Threads](https://openjdk.org/jeps/444) · [Oracle: Virtual Threads](https://docs.oracle.com/en/java/javase/26/core/virtual-threads.html)
  Definição oficial de thread e o guia das virtual threads. Usar para: fases 20 e 30.

### Ferramentas, Spring e persistência (ponte e fases 6–12)

- [Spring Boot: Structuring Your Code](https://docs.spring.io/spring-boot/reference/using/structuring-your-code.html)
  Evitar o default package; a class principal no package de topo; o exemplo de layout por funcionalidade (`customer`, `order`). Usar para: Lição 16 e a estrutura do projeto da loja (fase 9).

- [IntelliJ IDEA: Debug code](https://www.jetbrains.com/help/idea/debugging-code.html) · [Debug your first Java application](https://www.jetbrains.com/help/idea/debugging-your-first-java-application.html) (fonte principal da Lição 17) · [Step through the program](https://www.jetbrains.com/help/idea/stepping-through-the-program.html) · [Breakpoints](https://www.jetbrains.com/help/idea/using-breakpoints.html) · [Examine suspended program](https://www.jetbrains.com/help/idea/examining-suspended-program.html) · [Windows keymap](https://www.jetbrains.com/help/idea/reference-keymap-win-default.html)
  Breakpoints (line, condicional, exception), stepping, Frames e Variables, Evaluate (com o aviso dos side effects) e os atalhos do Windows. Usar para: Lição 17 e `reference/ferramentas.html`.
- [JPDA Architecture](https://docs.oracle.com/en/java/javase/25/docs/specs/jpda/architecture.html) · [Connection and Invocation Details](https://docs.oracle.com/en/java/javase/25/docs/specs/jpda/conninv.html) · [manual do `jdb`](https://docs.oracle.com/en/java/javase/25/docs/specs/man/jdb.html) · [IntelliJ: remote debug](https://www.jetbrains.com/help/idea/tutorial-remote-debug.html)
  O que está por baixo do debugger: JVM TI, JDWP e JDI; as opções do `-agentlib:jdwp` (`suspend=y` por omissão). Usar para: Lição 17 e o remote debug de um contentor (fase 21). As páginas não falam de segurança: tratar a exposição da porta de debug na fase 29.
- [JUnit User Guide](https://docs.junit.org/current/user-guide/)
  O guia oficial da versão atual (exige Java 17 ou superior): `assertEquals`, `assertThrows`, testes parametrizados. Usar para: a ponte (o essencial) e fase 6 (a fundo).
- [_Pro Git_ — Scott Chacon e Ben Straub (gratuito)](https://git-scm.com/book/en/v2)
  O livro oficial do Git. Usar para: a ponte (commit, log, diff) e fase 6 (branches, merge, rebase).
- [Semantic Versioning](https://semver.org/) · [Maven: Dependency Mechanism](https://maven.apache.org/guides/introduction/introduction-to-dependency-mechanism.html)
  MAJOR.MINOR.PATCH, dependências transitivas e resolução de conflitos. Usar para: fases 6 e 17.
- [Docker: Get started](https://docs.docker.com/get-started/) · [Docker Compose](https://docs.docker.com/compose/) · [Testcontainers for Java](https://java.testcontainers.org/)
  Imagens, containers, volumes e `compose`; bases de dados reais nos testes. Usar para: fases 7, 11 e 21.
- [PostgreSQL: Tutorial](https://www.postgresql.org/docs/current/tutorial.html) · [Constraints](https://www.postgresql.org/docs/current/ddl-constraints.html) · [Aggregate Functions](https://www.postgresql.org/docs/current/tutorial-agg.html) · [Window Functions](https://www.postgresql.org/docs/current/tutorial-window.html)
  Fonte principal de SQL: o tutorial oficial, das tabelas aos joins, agregações e window functions. Usar para: fases 7 e 18.
- [RFC 6265: HTTP State Management Mechanism](https://www.rfc-editor.org/rfc/rfc6265)
  A norma dos cookies. Usar para: fase 8 (cookies e sessões).
- [Spring Guide: Building a RESTful Web Service](https://spring.io/guides/gs/rest-service) · [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)
  O primeiro endpoint com start.spring.io; depois CRUD, JPA e erros. Usar para: fase 9 e projeto contínuo.
- [Spring Academy](https://spring.academy/)
  Cursos oficiais e gratuitos de Spring (Boot, MVC, Security, Testing). Usar para: aprofundar depois das lições de Spring.
- [Spring Boot: Dependency Versions](https://docs.spring.io/spring-boot/appendix/dependency-versions/index.html)
  O BOM: porque não escreves versões. Usar para: fase 9.
- [Jackson docs](https://github.com/FasterXML/jackson-docs)
  Serialização JSON: datas, null, campos desconhecidos. Usar para: fase 9.
- [Michael Nygard: Documenting Architecture Decisions](https://cognitect.com/blog/2011/11/15/documenting-architecture-decisions)
  O artigo de 2011 que deu origem aos ADRs. Usar para: o registo de decisões do projeto (desde a fase 9) e fase 34.
- [Jakarta Persistence 3.2, §2.1 The Entity Class](https://jakarta.ee/specifications/persistence/3.2/jakarta-persistence-spec-3.2)
  Constructor sem parâmetros, não final, não pode ser record. Usar para: Lição 10 (ponte) e fase 10.
- [MapStruct](https://mapstruct.org/) · [Lombok](https://projectlombok.org/) · [Spring Data JPA: Auditing](https://docs.spring.io/spring-data/jpa/reference/auditing.html)
  Mapping entity ↔ DTO, geração de código e `@CreatedDate`. Usar para: fase 10.
- [Spring Boot: Testing Spring Boot Applications](https://docs.spring.io/spring-boot/reference/testing/spring-boot-applications.html)
  `@SpringBootTest`, test slices (`@WebMvcTest`, `@DataJpaTest`) e `@MockitoBean`. Usar para: fase 11.
- [Use The Index, Luke — Markus Winand](https://use-the-index-luke.com/)
  Livro online gratuito sobre índices SQL; a secção de [índices compostos](https://use-the-index-luke.com/sql/where-clause/the-equals-operator/concatenated-keys) explica porque é que a ordem das colunas importa. Usar para: fases 7 e 18.
- [RGPD (Regulamento 2016/679)](https://eur-lex.europa.eu/eli/reg/2016/679/oj) · [CNPD](https://www.cnpd.pt/)
  O texto da lei e a autoridade portuguesa. Usar para: fases 12 e 29.
- [OWASP: CSRF Prevention Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/Cross-Site_Request_Forgery_Prevention_Cheat_Sheet.html) · [OWASP API Security Top 10 (2023)](https://owasp.org/API-Security/editions/2023/en/0x11-t10/)
  Defesas contra CSRF; os 10 riscos das APIs, com a BOLA (Broken Object Level Authorization) em n.º 1. Usar para: fase 12.
- [Keycloak](https://www.keycloak.org/)
  Identity and access management open source, para OAuth2/OpenID Connect em local. Usar para: fase 12.

### Design e arquitetura (Etapa C, fases 13–17)

- [Martin Fowler: TellDontAsk](https://martinfowler.com/bliki/TellDontAsk.html) · [POJO](https://martinfowler.com/bliki/POJO.html) · [FlagArgument](https://martinfowler.com/bliki/FlagArgument.html)
  "Diz, não perguntes", a origem do termo POJO e porque evitar parâmetros booleanos. Usar para: Lições 5 e 10, fases 13–14.
- [Refactoring.Guru: Design Patterns](https://refactoring.guru/design-patterns/catalog) · [exemplos em Java](https://github.com/RefactoringGuru/design-patterns-java)
  Catálogo ilustrado dos padrões GoF. Usar para: fase 14.
- [Martin Fowler: Catalog of Patterns of Enterprise Application Architecture](https://martinfowler.com/eaaCatalog/)
  Repository, Service Layer, Unit of Work, Identity Map, DTO, Money. Usar para: fase 14 e para explicar o que o Hibernate faz.
- [Alistair Cockburn: Hexagonal Architecture](https://alistaircockburn.com/Articles/Hexagonal-Architecture) · [Eric Evans: DDD Reference (PDF)](https://domainlanguage.com/wp-content/uploads/2016/05/DDD_Reference_2015-03.pdf)
  Ports & adapters no original; definições oficiais de bounded context e aggregates. Usar para: fase 15.
- [Martin Fowler: Transaction Script](https://martinfowler.com/eaaCatalog/transactionScript.html) · [Anemic Domain Model](https://martinfowler.com/bliki/AnemicDomainModel.html) · [Strangler Fig](https://martinfowler.com/bliki/StranglerFigApplication.html)
  Onde vivem as regras de negócio; o antipadrão do modelo sem comportamento; substituir um sistema aos poucos. Usar para: fases 15, 16 e 25.
- [EventStorming — Alberto Brandolini](https://www.eventstorming.com/)
  Workshop para descobrir o domínio com o negócio. Usar para: fase 15.
- [Spring Modulith](https://spring.io/projects/spring-modulith) · [ArchUnit](https://www.archunit.org/)
  Módulos verificados dentro de um monolito; regras de arquitetura escritas como testes. Usar para: fase 15 e P3.
- [Spring Boot 3.0 Migration Guide](https://github.com/spring-projects/spring-boot/wiki/Spring-Boot-3.0-Migration-Guide)
  O upgrade real de javax para jakarta. Usar para: fase 16.
- [OpenAPI Generator](https://openapi-generator.tech/) · [Spring Batch](https://spring.io/projects/spring-batch)
  Clientes gerados a partir do contrato; jobs batch (a faturação mensal). Usar para: fase 17.
- [Spring Framework: REST Clients](https://docs.spring.io/spring-framework/reference/integration/rest-clients.html) · [Resilience4j](https://resilience4j.readme.io/) · [WireMock](https://wiremock.org/)
  `RestClient` e clientes declarativos (`@HttpExchange`); retries e circuit breakers; APIs simuladas nos testes. Usar para: fases 17 e 25.

### Dados, desempenho e concorrência (fases 18–20, 28 e 30)

- [PostgreSQL: Explicit Locking](https://www.postgresql.org/docs/current/explicit-locking.html) · [Transaction Isolation](https://www.postgresql.org/docs/current/transaction-iso.html) · [Row Security Policies](https://www.postgresql.org/docs/current/ddl-rowsecurity.html)
  Locks de tabela e de linha, `SELECT FOR UPDATE`, níveis de isolamento, RLS. Usar para: fase 18 (e 23, multi-tenancy).
- [Hibernate: Locking](https://docs.hibernate.org/orm/5.2/userguide/html_single/chapters/locking/Locking.html)
  Optimistic (`@Version`) e pessimistic locking. Guia da versão 5.2: confirmar a API atual no guia 6/7 antes de ensinar. Usar para: fase 20.
- [Azure Architecture Center: Cache-Aside pattern](https://learn.microsoft.com/en-us/azure/architecture/patterns/cache-aside)
  O padrão de cache mais comum, dentro do catálogo de cloud design patterns. Usar para: fase 19 (e o catálogo nas fases 23–25).
- [Javadoc `ThreadLocal`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/ThreadLocal.html) · [`CompletableFuture`](https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/concurrent/CompletableFuture.html) · [JEP 506: Scoped Values](https://openjdk.org/jeps/506)
  Valores por thread e a alternativa moderna (definitiva no JDK 25); compor tarefas assíncronas. Usar para: fase 20.
- [Project Reactor](https://projectreactor.io/docs)
  A base do WebFlux. Usar para: fase 20 (reconhecer a programação reativa).
- [Livro: _Designing Data-Intensive Applications_, 2.ª ed. (2026) — Kleppmann & Riccomini](https://martin.kleppmann.com/2026/03/24/designing-data-intensive-applications-2e.html)
  Bases de dados, replicação e sistemas distribuídos. Usar para: fases 7, 18, 24 e 28.
- [MongoDB: Data Modeling](https://www.mongodb.com/docs/manual/core/data-modeling-introduction/) · [Elasticsearch Reference](https://www.elastic.co/guide/en/elasticsearch/reference/current/index.html)
  Modelação de documentos; inverted index e relevância. Usar para: fase 28.
- [Raft](https://raft.github.io/) · [Martin Kleppmann: How to do distributed locking](https://martin.kleppmann.com/2016/02/08/how-to-do-distributed-locking.html)
  Consenso explicado com animação; porque um lock distribuído precisa de fencing tokens. Usar para: fase 28.
- [PostgreSQL: Materialized Views](https://www.postgresql.org/docs/current/rules-materializedviews.html)
  O resultado de uma query pesada guardado e atualizado à parte. Usar para: fase 28 (OLTP vs OLAP).
- [JEP 328: Flight Recorder](https://openjdk.org/jeps/328) · [GraalVM Native Image](https://www.graalvm.org/latest/reference-manual/native-image/) · [Project Leyden](https://openjdk.org/projects/leyden/) · [JEP 483: Ahead-of-Time Class Loading & Linking](https://openjdk.org/jeps/483)
  Profiling em produção; compilar para nativo vs o AOT cache do JDK (desde o JDK 24). Usar para: fase 30.

### Produção, cloud e operações (fases 21, 26, 27 e 29)

- [Continuous Delivery — Jez Humble & David Farley](https://continuousdelivery.com/) · [GitHub Actions](https://docs.github.com/en/actions)
  Os princípios e a ferramenta do pipeline. Usar para: fase 21 e `reference/escada-do-deploy.html`.
- [Martin Fowler: Feature Toggles](https://martinfowler.com/articles/feature-toggles.html) · [Blue-Green Deployment](https://martinfowler.com/bliki/BlueGreenDeployment.html) · [Canary Release](https://martinfowler.com/bliki/CanaryRelease.html)
  Lançar sem parar a loja e desligar sem deploy. Usar para: fase 21.
- [Prometheus](https://prometheus.io/docs/introduction/overview/) · [Grafana](https://grafana.com/docs/grafana/latest/) · [Loki](https://grafana.com/docs/loki/latest/) · [Jaeger](https://www.jaegertracing.io/docs/) · [OpenTelemetry](https://opentelemetry.io/docs/what-is-opentelemetry/)
  Métricas, dashboards, logs e traces. Usar para: fase 21 e projetos P2/P3.
- [Kubernetes: Concepts](https://kubernetes.io/docs/concepts/) · [Istio: What is Istio?](https://istio.io/latest/docs/overview/what-is-istio/)
  Pods, deployments, services; service mesh. Usar para: fase 26.
- [Helm](https://helm.sh/docs/) · [Kustomize](https://kustomize.io/) · [Argo CD](https://argo-cd.readthedocs.io/en/stable/) · [OpenGitOps](https://opengitops.dev/)
  Empacotar para o Kubernetes e o deploy pull (degrau 5). Usar para: fase 26.
- [Spring Boot: Graceful Shutdown](https://docs.spring.io/spring-boot/reference/web/graceful-shutdown.html)
  Acabar os pedidos a meio antes de parar. Usar para: fase 26.
- [AWS Well-Architected Framework](https://docs.aws.amazon.com/wellarchitected/latest/framework/welcome.html) · [AWS Fargate](https://docs.aws.amazon.com/AmazonECS/latest/developerguide/AWS_Fargate.html) · [GitHub Actions: OIDC na AWS](https://docs.github.com/en/actions/security-for-github-actions/security-hardening-your-deployments/configuring-openid-connect-in-amazon-web-services)
  Boas práticas da AWS, containers sem servidores e CI sem chaves permanentes (degrau 4). Usar para: fase 27.
- [Terraform](https://developer.hashicorp.com/terraform/docs)
  Infrastructure as Code: state, modules, plan/apply. Usar para: fase 27.
- [AWS Lambda: Java](https://docs.aws.amazon.com/lambda/latest/dg/lambda-java.html) · [SnapStart](https://docs.aws.amazon.com/lambda/latest/dg/snapstart.html)
  Funções Lambda em Java e o arranque a partir de um snapshot. Usar para: fase 27 (serverless).
- [Google: livros de SRE (gratuitos)](https://sre.google/books/)
  SLOs, error budgets, alerting. Usar para: fase 29.
- [PostgreSQL: Continuous Archiving and Point-in-Time Recovery](https://www.postgresql.org/docs/current/continuous-archiving.html) · [AWS: Disaster Recovery of Workloads on AWS](https://docs.aws.amazon.com/whitepapers/latest/disaster-recovery-workloads-on-aws/disaster-recovery-workloads-on-aws.html)
  Restaurar até um instante exato; RPO, RTO e as estratégias de disaster recovery. Usar para: fase 29.

### Sistemas e comunicação (fases 22–25 e 31–33)

- [_High Performance Browser Networking_ — Ilya Grigorik (gratuito)](https://hpbn.co/)
  TCP, UDP, TLS, HTTP/1.1, HTTP/2 do ponto de vista do desempenho. É de 2013: não cobre HTTP/3. Usar para: fase 22.
- [RFC 9114: HTTP/3](https://www.rfc-editor.org/rfc/rfc9114)
  O HTTP/3 sobre QUIC. Usar para: fase 22.
- [Livro: _Fundamentals of Software Architecture_, 2.ª ed. (2025) — Richards & Ford](https://www.oreilly.com/library/view/fundamentals-of-software/9781098175504/)
  Estilos e características arquiteturais, trade-offs. Usar para: fase 23.
- [C4 model — Simon Brown](https://c4model.com/)
  Diagramas de arquitetura em 4 níveis: context, containers, components, code. Usar para: fases 23 e 34.
- [Martin Fowler: Event Sourcing](https://martinfowler.com/eaaDev/EventSourcing.html) · [CQRS](https://martinfowler.com/bliki/CQRS.html)
  Os dois padrões, por quem os popularizou. Usar para: fase 24.
- [Debezium](https://debezium.io/documentation/) · [Temporal](https://docs.temporal.io/)
  CDC (ler as alterações da base de dados) para o outbox; workflows duradouros para orquestrar sagas. Usar para: fase 24.
- [Azure Architecture Center: Saga](https://learn.microsoft.com/en-us/azure/architecture/patterns/saga) · [Compensating Transaction](https://learn.microsoft.com/en-us/azure/architecture/patterns/compensating-transaction)
  Compensable, pivot e retryable transactions; porque é que não se pode simplesmente repor o estado anterior; passos de compensação idempotent. Usar para: fase 24 (e a pergunta de Produto da Lição 14).
- [Adyen: Partial payments](https://docs.adyen.com/online-payments/partial-payments)
  Um caso real de pagamento dividido (cartão-presente + outro método): order para o total, expira em 24 h por omissão, e os pagamentos parciais são cancelados ou reembolsados se não for paga. Usar para: fases 17 e 24.
- [microservices.io: API Gateway — Chris Richardson](https://microservices.io/patterns/apigateway.html) · [Pact](https://docs.pact.io/)
  Padrões de microsserviços; contract testing. Usar para: fase 25.
- [GraphQL: Learn](https://graphql.org/learn/) · [Spring for GraphQL](https://spring.io/projects/spring-graphql) · [RFC 6455: WebSocket](https://www.rfc-editor.org/rfc/rfc6455)
  Comunicação para além do REST. Usar para: fase 31.
- [Spring AI](https://docs.spring.io/spring-ai/reference/)
  LLMs a partir do Spring: structured output, tool calling, RAG. Usar para: fase 32.
- [Model Context Protocol](https://modelcontextprotocol.io/) · [Spring AI: MCP](https://docs.spring.io/spring-ai/reference/api/mcp/mcp-overview.html)
  O protocolo para ligar agentes de IA a ferramentas e dados; servidores MCP em Spring. Usar para: fase 32.
- [The System Design Primer](https://github.com/donnemartin/system-design-primer)
  O método e os casos clássicos de system design. Usar para: fase 33.

### Carreira e níveis

- [roadmap.sh: Backend](https://roadmap.sh/backend) · [Java](https://roadmap.sh/java) · [Spring Boot](https://roadmap.sh/spring-boot) ([dados no GitHub](https://github.com/nilbuild/developer-roadmap))
  Roadmaps da comunidade; a lista de tópicos está em `roadmaps/<nome>/content/` (repositório `nilbuild/developer-roadmap`, verificado em 2026-12-14). Usar para: verificar se o currículo cobre o que o mercado espera.
- [Dropbox Engineering Career Framework](https://dropbox.github.io/dbx-career-framework/)
  Níveis IC1–IC7 com expectativas concretas. Usar para: distinguir júnior, intermédio e sénior; definir marcos.
- [StaffEng — Will Larson](https://staffeng.com/)
  O que muda acima de sénior. Usar para: fase 34 e "depois do sénior".
- [Design Docs at Google — Malte Ubl (2020)](https://www.industrialempathy.com/posts/design-docs-at-google/)
  Para que serve um design doc, o que leva e quando não vale a pena. Usar para: o design doc do Marco 2.
- [MIT CAPD: Using the STAR method for your next behavioral interview](https://capd.mit.edu/resources/the-star-method-for-behavioral-interviews/)
  Situação, tarefa, ação, resultado, com uma folha de preparação. Usar para: a parte comportamental das entrevistas simuladas dos Marcos 2 e 3.

- [Oracle Core Libraries: "Creating Unmodifiable Lists, Sets, and Maps"](https://docs.oracle.com/en/java/javase/25/core/creating-immutable-lists-sets-and-maps.html)
  `List.of`/`copyOf`, unmodifiable vs immutable, poupança de espaço. Com o Javadoc de `List`, `Collections.unmodifiableList` (view) e `Record` ("shallowly immutable"). Verificadas em 2026-12-23. Fonte principal da Lição 33.

- [Java Tutorials: "The Collection Interface"](https://docs.oracle.com/javase/tutorial/collections/interfaces/collection.html) · [JLS §14.14.2](https://docs.oracle.com/javase/specs/jls/se25/html/jls-14.html#jls-14.14.2)
  O for each traduzido para `Iterator`, e `Iterator.remove`. Com o Javadoc de `ArrayList` (fail-fast, best-effort) e de `ConcurrentModificationException` (basta uma thread). Verificadas em 2026-12-23. Fonte principal da Lição 34.

## Wisdom (Communities)

- [Lisbon JUG — Meetup](https://www.meetup.com/lisbon-jug)
  Java User Group de Lisboa, o mais ativo de Portugal, com encontros mensais. Trabalha em conjunto com o Coimbra JUG; existe também um Porto JUG. Usar para: networking, vagas em Portugal, ver como devs sénior pensam.
- [SouJava](https://soujava.org.br) · [Meetup](https://www.meetup.com/SouJava)
  Grupo de utilizadores Java brasileiro, o maior do mundo; conteúdo e eventos online. Usar para: conteúdo técnico em português (do Brasil).
- [GUJ — Grupo de Usuários Java](https://www.guj.com.br)
  Fórum brasileiro de Java desde 2002. Usar para: dúvidas técnicas em português.

## Gaps

- Fonte confiável e atualizada para **preparação de entrevistas Java júnior em Portugal** (perguntas comuns, formato de take-home).
- Fonte primária sobre **expectativas de sénior** (não staff) em empresas portuguesas/europeias: career ladders públicos.
- Atividade atual do Porto JUG (não confirmada); o PT.JUG nacional está a encerrar o grupo no Meetup (out. 2026).
- [Stripe: Place a hold on a payment method](https://docs.stripe.com/payments/place-a-hold-on-a-payment-method): autorizar (reservar) e capturar depois; a reserva expira (7 dias nos cartões). Modelo para "guardar sem descontar" (L16, pergunta de Produto).
- [Oracle Java Tutorial: "Autoboxing and Unboxing"](https://docs.oracle.com/javase/tutorial/java/data/autoboxing.html) · [JLS §5.1.7 Boxing Conversion](https://docs.oracle.com/javase/specs/jls/se25/html/jls-5.html#jls-5.1.7) · [§5.1.8 Unboxing Conversion](https://docs.oracle.com/javase/specs/jls/se25/html/jls-5.html#jls-5.1.8)
  Definição de autoboxing/unboxing; a cache -128..127 garantida para constantes; "If r is null, unboxing conversion throws a NullPointerException". O Javadoc de `Long.valueOf(long)`/`Integer.valueOf(int)` garante a cache -128..127 também em runtime. JEP 390 (constructors dos wrappers deprecated for removal) e JEP 358 (Helpful NPEs). JLS §15.12.2 (1.ª fase do overload sem boxing → `List<Integer>.remove(int)`). Verificadas em 2026-12-22. Fonte principal da Lição 27.
