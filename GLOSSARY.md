# Glossário: Backend Java

Linguagem canónica deste espaço de estudo. Termos em inglês (o nome usado na indústria), com a tradução entre parênteses. Um termo só entra aqui depois de o utilizador o saber usar corretamente.

## Fundamentos

**Static typing** (tipagem estática):
Propriedade do Java em que cada variável tem um tipo declarado, que não muda e é verificado pelo compiler antes de o programa correr.
_Evitar_: tipagem forte (é outro conceito)

**Compiler** (compilador):
Programa (`javac`, ou o `java` em modo de ficheiro único) que lê o código-fonte todo e o traduz para bytecode, recusando-o se os tipos não baterem certo.

**Compilation error** (erro de compilação):
Recusa do compiler, com ficheiro:linha, descrição e posição (`^`). Quando acontece, nenhuma linha do programa corre.
_Evitar_: runtime error (é outro conceito: acontece com o programa já a correr)

**Call stack** (pilha de chamadas) e **frame**:
A call stack é a pilha de frames de uma thread. Cada chamada a um method empilha um frame, com os parâmetros e as variáveis locais; o `return` retira-o e a execução volta a quem chamou.

**Thread** (fio de execução):
Uma execução independente dentro do programa, com a sua própria call stack. O `main` corre numa; um programa pode ter várias a correr ao mesmo tempo.

**Heap**:
Zona de memória onde vivem os objects e os arrays criados com `new`. Uma variável local, na call stack, guarda só a reference para lá.

**Garbage collector** (GC, recolha de lixo) e **GC roots** (raízes):
A parte da JVM que recupera a memória dos objects unreachable. Parte das raízes (variáveis dos frames na stack, fields `static`) e marca tudo o que alcança; o resto é lixo. Corre quando a JVM decide, não quando o method acaba.
_Evitar_: "o GC apaga o object quando o method termina" ou "no `= null`"

**Young generation** e **old generation** (gerações):
As duas zonas do heap. Os objects novos nascem na young; a maioria morre lá (weak generational hypothesis) e é recolhida numa **minor collection**, rápida. Os que sobrevivem passam para a old, recolhida numa **major collection**, que percorre o heap inteiro.

**Memory leak** (fuga de memória), em Java:
Objects que o programa já não vai usar mas que continuam alcançáveis (num `Map` nunca limpo, numa cache sem limite), por isso o GC não os pode recuperar. Termina em `OutOfMemoryError: Java heap space`.
_Evitar_: "Java não tem memory leaks porque tem GC"

**Wrapper class** (classe invólucro), **autoboxing** e **unboxing**:
O object que embrulha um primitive (`Integer` para `int`, `Long` para `long`…), para entrar em coleções e para poder ser `null`. O javac converte sozinho: autoboxing escreve `Integer.valueOf(x)`, unboxing escreve `x.intValue()` (NPE se `x` for null). Entre dois wrappers, o `==` compara references (só "funciona" de -128 a 127, pela cache): usa `equals`.
_Evitar_: `==` entre `Long`/`Integer`

**Identity** (identidade) vs **equality** (igualdade):
Identity: é o mesmo object (`==`, e o `equals` herdado de `Object`). Equality: "é o mesmo" pela regra do negócio (o mesmo cliente pelo email), definida ao reescrever `equals(Object)` com `@Override`. Um `equals` só é igual a objects do seu tipo.
_Evitar_: `equals(Customer)` (é um overload, não reescreve nada)

**Hash code**, **bucket** (gaveta) e **collision** (colisão):
O número que o `hashCode()` devolve; um `HashSet`/`HashMap` usa-o para escolher o bucket, e só depois chama o `equals` dentro dele. Contrato: objects iguais ⇒ o mesmo hash code; diferentes podem coincidir (collision, permitida). Reescreves o `equals`, reescreves o `hashCode`, com os mesmos fields e nada que mude.

**Overflow** (transbordo):
Resultado de uma conta com inteiros que passa o limite do tipo e dá a volta, em silêncio: `Integer.MAX_VALUE + 1` é `Integer.MIN_VALUE`. `Math.addExact` lança `ArithmeticException` em vez disso.
_Evitar_: "o overflow lança exception" (é silencioso)

**Widening** (alargamento) e **narrowing** (estreitamento):
Conversões entre tipos numéricos. Widening (`int` → `long`) é automático e não perde nada; narrowing (`double` → `int`) exige um cast e pode perder informação.

**Compact source file**:
Ficheiro `.java` com um `void main()` sem `class` à volta (JDK 25, JEP 512). Serve para programas curtos de estudo. Está sempre no unnamed package (não aceita a linha `package`) e importa sozinho tudo o que o module `java.base` exporta; uma class normal só recebe o `java.lang`.

## Dinheiro

**Binary floating point** (vírgula flutuante binária):
Forma como o `double` guarda números: frações em base 2, com 64 bits (IEEE 754). Frações decimais como 0,1 não têm representação exata, por isso os cálculos acumulam pequenos erros.
_Evitar_: "o double perde bits" (não se perde nada inteiro; são aproximações)

**BigDecimal**:
Decimal exato do Java (`java.math`): um unscaled value (inteiro sem escala) mais uma scale (escala): 49,90 = 4990 com scale 2. É o tipo certo para dinheiro; cria-se a partir de texto, compara-se com `compareTo` e é immutable (imutável).

**Scale** (escala):
Número de casas decimais de um `BigDecimal`: `5.50` tem scale 2 e `5.5` tem scale 1. O `equals` compara valor e scale (`5.50` ≠ `5.5`); o `compareTo` só o valor.
_Evitar_: `equals` para comparar dinheiro (usa `compareTo`)

**Rounding mode** (modo de arredondamento):
Regra que decide o que acontece ao dígito a mais quando a scale diminui: `HALF_UP` (0,125 → 0,13), `HALF_EVEN` (0,125 → 0,12, o arredondamento do banqueiro) ou `DOWN` (corta).

**Allocation** (alocação):
Repartir um montante em partes cuja soma dá exatamente o total, com o resto distribuído cêntimo a cêntimo pelas primeiras partes (100,01 € em 3: 33,34 + 33,34 + 33,33).
_Evitar_: dividir e arredondar cada parte (a soma deixa de bater certo)

## Orientação a objetos

**Class** (classe) e **object** (objeto):
A class é o molde (um tipo teu). O object, ou instance (instância), é cada coisa concreta criada com `new`, que vive no heap.

**Record** (registo):
Class restrita para agrupar valores: o compiler gera fields `private final`, constructor, accessors, `toString`, `equals` e `hashCode`. É immutable.

**Constructor** (construtor):
Código que corre uma vez, quando o object nasce. Tem o mesmo nome que o tipo e não tem tipo de retorno.
_Evitar_: dizer que o constructor "devolve o object" (quem devolve a reference é o `new`)

**Field** (campo) e **`this`**:
Um field é uma variável declarada na class, de que cada object tem a sua cópia: é o estado do object. `this` é a reference para o object atual; `this.price = price` distingue o field do parâmetro com o mesmo nome.

**Compact constructor** (construtor compacto):
Constructor de um record sem lista de parâmetros, onde se validam (e normalizam) os valores; a atribuição aos fields acontece sozinha no fim.

**Reference** (referência):
O que uma variável de tipo object guarda: o endereço de um object no heap, nunca o object em si. `b = a` copia a reference.

**Invariant** (invariante):
Regra que é sempre verdadeira para um object válido, por exemplo "quantidade > 0". Garante-se no constructor e, num object mutable, também em cada method que muda o state.

**Encapsulation** (encapsulamento):
Esconder o estado de um object (`private`) e deixá-lo mudar só através de methods que garantem os seus invariants.

**Immutable** (imutável) e **mutable** (mutável):
Um object immutable não muda depois de criado: "mudar" dá um object novo (`String`, `BigDecimal`, records). Um mutable muda o seu estado (o saldo de um `GiftCard`).
_Evitar_: confundir o valor (10,00 €, immutable) com o saldo de um cartão (estado que aponta para valores diferentes ao longo do tempo)

**Getter** e **setter**:
Methods convencionados para ler (`getX`, ou `isX` num boolean) e escrever (`setX`) um field. Um setter público deixa qualquer código saltar as regras do object.
_Evitar_: setters em objects com invariants (prefere methods com nome de negócio, como `redeem`)

**Tell, Don't Ask** (diz, não perguntes):
Princípio de design: em vez de pedir os dados a um object e decidir fora dele, diz-lhe o que fazer e deixa a regra lá dentro (`card.redeem(amount)`).

**POJO** e **JavaBean**:
POJO (Plain Old Java Object) é um object Java simples, que não depende de nenhum framework. Um JavaBean é um POJO com constructor sem argumentos e getters/setters: a convenção que o JPA e muitos frameworks esperam.

**Static** (estático):
Pertence à class e não a cada object: existe uma só cópia, mesmo sem nenhum object criado. Um static method não tem `this`.
_Evitar_: "static quer dizer que não muda" (isso é o `final`)

**Constant** (constante):
Field `static final` com nome em maiúsculas (`FREE_SHIPPING_THRESHOLD`). Só é verdadeiramente constante se apontar para um object immutable.

**Magic number** (número mágico):
Valor solto no código sem nome que diga o que é (`new BigDecimal("50.00")` repetido). Substitui-se por uma constant.

**Final**:
Fecha uma coisa: variável (atribuída uma vez), field (até ao fim do constructor), method (sem override), class (sem extends).
_Evitar_: "final = immutable" (fecha a variável, não o object)

**Static factory method** (método de fábrica estático):
Static method que cria e devolve um object, com nome próprio: `Money.euros("10.00")`, `BigDecimal.valueOf`, `List.of`.

**Utility class** (classe utilitária):
Class só com constantes e static methods, `final` e com constructor `private` (como `Math`). Nunca se cria um object dela.

**Value object** (objeto de valor):
Object definido só pelo valor que tem, sem identidade própria: 10,00 € é igual a outros 10,00 €. Immutable; "mudar" cria um novo. Em Java: um record (`Money`).

**Enum** (enumeração):
Tipo com um conjunto fechado de valores conhecidos ao compilar (`OrderStatus`). Por baixo, uma class final com uma instance `static final` por constante; compara-se com `==`. Para valores que mudam sem deploy (códigos promocionais, categorias), usar dados na BD.
_Evitar_: guardar o `ordinal()`

**State machine** (máquina de estados):
Os estados de uma entidade e as transições permitidas entre eles. Uma transição proibida lança `IllegalStateException`, e o estado não muda.

**Switch expression** (expressão switch):
`switch` com `case X ->` que devolve um valor, sem fall-through, e tem de ser exaustivo. Sem `default`, uma constante nova faz o compiler apontar cada switch por decidir.

**Interface**:
Contract (contrato): lista de methods que um tipo promete ter, sem dizer como. Não tem fields nem se instancia. Uma class pode implementar várias (`implements A, B`).

**Polymorphism** (polimorfismo):
A mesma chamada corre código diferente consoante o object: `p.discountFor(subtotal)` corre o do `PercentOff` ou o do `FixedOff`.

**Dynamic dispatch** (despacho dinâmico):
A JVM escolhe o method a correr pela class do object, ao correr; o compiler só verifica se o tipo da variável tem esse method. Vale também dentro de default methods e de methods da superclass (`this` é o object real).

**Default method** (método por omissão):
Method com corpo numa interface, herdado por quem a implementa e reescrevível com `@Override`. Não pode ser `final`.

**Sealed** (selado):
Interface ou class com lista fechada de quem a pode implementar/estender (`permits`). Permite switch exaustivo sem `default`.

**Inheritance** (herança):
Uma class (subclass) estende outra (superclass) com `extends` e herda os seus fields e methods. Só uma superclass por class. Teste: "X é um Y".
_Evitar_: usar só para reaproveitar código quando a frase certa é "tem um"

**Abstract class** (classe abstrata):
Class que não se instancia e pode ter abstract methods, mas também tem estado, constructors e methods normais. Para famílias com dados e regras comuns.

**Overriding** (reescrita):
Uma subclass reescreve um method herdado, com `@Override`. `super.method()` chama a versão de cima. Um method `final` não pode ser reescrito. Regras: mesma assinatura, retorno igual ou subtipo (**covariant return type**), acesso igual ou mais largo. Escolhido em runtime, pelo object.

**Overloading** (sobrecarga):
Vários methods com o mesmo nome e tipos de parâmetros diferentes (`line(Payment)`, `line(CardPayment)`). O compiler escolhe qual, pelos tipos **declarados** dos argumentos, e grava a escolha no bytecode.
_Evitar_: confundir com overriding (outro momento, outra entidade)

**Method signature** (assinatura do método):
Nome do method + tipos dos parâmetros. O tipo de retorno não faz parte: dois methods que só diferem no retorno não compilam.

**Static binding** vs **dynamic binding** (ligação estática vs dinâmica):
Static binding: a decisão é tomada em compile time (overloads, methods `static`, `private`). Dynamic binding: é tomada em runtime, pela class do object (overrides). O dynamic dispatch é o dynamic binding dos methods de instância.

**Binary compatibility** (compatibilidade binária):
Trocar uma class já compilada sem recompilar quem a usa. Um override novo é encontrado pelos `.class` antigos (a JVM procura o corpo ao correr); um overload novo não é usado até quem chama ser recompilado, porque a assinatura ficou gravada (JLS §13.4.23). Prova prática de quem escolheu: o javac ou a JVM.

**Single dispatch** (despacho simples):
O Java escolhe o corpo só pelo object à esquerda do ponto; a class real dos argumentos nunca conta. Por isso o comportamento que depende do tipo vai para o object (override), não para overloads de quem o recebe.

**Hiding** (ocultação):
Um method `static` na subclass, com a mesma assinatura de um `static` de cima, esconde-o, mas não o reescreve: a chamada é resolvida pelo tipo declarado (`invokestatic`).

**Liskov Substitution Principle** (princípio da substituição de Liskov):
O "L" do SOLID: onde serve um tipo, tem de servir qualquer subtipo, sem quem chama saber qual é. Não pedir mais (preconditions), não entregar menos (postconditions: nada de `null` onde se promete um valor), manter os invariants.

**Template method** (método modelo):
Design pattern: a superclass fixa o algoritmo num method `final` e deixa passos abstract para as subclasses (`pay()` chama `authorize()`).

**Composition** (composição):
Reutilizar uma class guardando um object dela num field ("tem um"), em vez de a estender. Preferir à inheritance (Effective Java, Item 18).

## Organização do código

**Package** (pacote):
Grupo de tipos relacionados, com um nome (`shop.payments`) que é também o caminho das pastas (`shop/payments/`). Dá um namespace aos nomes e é uma fronteira de acesso. Nomes em minúsculas, a começar pelo domínio invertido (`pt.loja.payments`). Os nomes não formam uma árvore: `shop` e `shop.payments` são packages sem relação.

**Fully qualified name** (nome totalmente qualificado):
Nome do package mais o nome da class: `shop.payments.Payment`. É o que fica no bytecode; o `import` só deixa escrever a versão curta.

**Unnamed package** (package sem nome, ou *default package*):
Onde ficam os ficheiros sem a linha `package`. Só para programas pequenos: nenhuma class de um package com nome consegue usar uma class do unnamed package.
_Evitar_: em código real (o Spring Boot desaconselha-o)

**Classpath**:
A lista de pastas e `.jar` onde a JVM procura as classes: `shop.payments.Payment` → `shop/payments/Payment.class`. Um `.class` fora do sítio dá `NoClassDefFoundError` ao correr.

**Access modifier** (modificador de acesso):
Quem pode usar uma class, constructor, method ou field: `private` (só a class de topo), sem modifier (**package-private**: o mesmo package), `protected` (o package e as subclasses, nos próprios objects) e `public` (todos). Regra: o acesso mais restrito que serve (Effective Java, Item 15).
_Evitar_: "protected é só para subclasses" (abre também ao package inteiro)

**Nested class** (classe aninhada): **static nested** vs **inner class**:
Class declarada dentro de outra. A static nested (`Order.Line`, e todos os records e enums aninhados) cria-se sem object de fora. A inner class (sem `static`) pertence a um object de fora: guarda uma reference escondida para ele (`this$0`) e mantém-no vivo no heap. Preferir static (Effective Java, Item 24).

**Module** (módulo):
Grupo de packages com nome, declarado em `module-info.java`: diz de que modules precisa (`requires`) e que packages abre (`exports`). Uma class `public` num package não exportado fica invisível fora do module. Sem `module-info`, o código está no unnamed module.

## Coleções e algoritmos

**Big-O** e **order of growth** (ordem de crescimento):
Como cresce o trabalho de uma operação quando o número de elementos (n) cresce. O(1): não depende de n (`get(i)`). O(n): cresce como n (`contains`). O(n²): n × n (um `contains` dentro de um ciclo de n voltas).
_Evitar_: medir só com dados de teste pequenos

**Capacity** (capacidade) de um `ArrayList`:
O tamanho do array interno, sempre ≥ `size()`. Quando enche, o `ArrayList` cria um array 1,5× maior e copia tudo. Os índices válidos vão até `size() - 1`, não até à capacity.

**Amortized constant time** (tempo constante amortizado):
Uma operação que às vezes é cara mas, em média, custa uma constante: o `add` do `ArrayList` copia tudo de vez em quando, mas n adds custam O(n) no total.

**Generics**: **type parameter** e **type argument**:
Uma class ou interface escrita para um tipo qualquer: `class Parcel<T>` declara o type parameter `T`; `Parcel<OrderLine>` passa o type argument `OrderLine`. O javac verifica os tipos e dispensa os casts. `<>` (diamond) copia o tipo da esquerda.

**Raw type** (tipo cru):
Uma class genérica usada sem `<…>` (`List skus`). Aceita tudo, com um simples aviso, e o erro só aparece em runtime como `ClassCastException`. Existe para o código anterior ao Java 5.
_Evitar_: raw types em código novo

**Type erasure** (apagamento de tipos):
Depois de verificar, o javac apaga os type arguments (passam a `Object`) e insere os casts. Em runtime, `List<String>` e `List<Integer>` são a mesma class. Por isso não há `new T()` nem `List<int>`.

**`var`** (local variable type inference):
O javac deduz o tipo de uma variável local a partir do valor. O tipo fica fixo em compile time: não é tipagem dinâmica.
_Evitar_: `var x = new ArrayList<>()` (dá `ArrayList<Object>`)

**Set** (conjunto):
Coleção sem elementos repetidos e sem posições. O `add` devolve `false` se o elemento já lá estava. Pergunta a que responde: "já existe?".

**Map** (mapa): **key** (chave) e **value** (valor):
Pares key → value; cada key aparece no máximo uma vez. O `put` numa key existente substitui o value. O `get` de uma key em falta devolve `null`.

**Entry** (entrada):
Um par key + value de um `Map`. Percorrem-se com `entrySet()`.

**`HashMap`** vs **`LinkedHashMap`** vs **`TreeMap`**:
Sem ordem garantida vs ordem de entrada vs ordenado pela key. O mesmo para `HashSet`, `LinkedHashSet` e `TreeSet`.

**Resize** e **load factor**:
Quando os pares passam de 75 % dos buckets (load factor 0,75), o `HashMap` duplica os buckets e volta a arrumar tudo. Mantém o `get` em O(1), e a ordem ao percorrer pode mudar.

**Stream** (fluxo) e **pipeline** (linha de montagem):
A stream faz passar os elementos de uma coleção, um a um, sem os guardar nem mexer na coleção. O pipeline é a sequência de operations por onde passam.
_Evitar_: copiar a lista antes de abrir a stream (não é preciso)

**Intermediate** vs **terminal operation** (operação intermédia vs terminal):
As intermediate (`filter`, `map`, `sorted`) devolvem outra stream e são lazy: só registam o que há a fazer. A terminal (`toList`, `findFirst`, `anyMatch`) põe tudo a correr e fecha o pipeline.

## Erros

**Exception** (exceção):
Object que representa um erro ao correr. O `throw` interrompe o method; se ninguém o apanhar (com `try`/`catch`, Lição 35), o programa para e imprime o stack trace.

**IllegalArgumentException** vs **IllegalStateException**:
`IllegalArgumentException`: o argumento recebido é inválido (quantidade 0). `IllegalStateException`: o pedido não é possível no estado atual do object (passar uma encomenda `CANCELLED` para `PAID`).

**Resource** (recurso) e **try-with-resources**:
Object que tem de ser fechado depois de usado, como uma ligação à base de dados. Implementa `AutoCloseable`, e o `try (…)` chama-lhe o `close()` à saída, com sucesso, exception ou `return`.

**Resource leak** (fuga de recursos):
Um recurso aberto que ninguém fechou. Num connection pool, cada fuga é uma ligação a menos, até os pedidos certos também falharem.
_Evitar_: confundir com memory leak (memória que o garbage collector não pode libertar)

**Suppressed exception** (exceção suprimida):
A que o `close()` lança quando o corpo do `try (…)` já tinha lançado outra. Vai agarrada à primeira, que é a que sobe.
_Evitar_: confundir com a cause (`Caused by`), que é a origem do erro
