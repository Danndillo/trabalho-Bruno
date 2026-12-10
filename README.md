# Cadastro de Participantes

Atividade em grupo de Programação II (2026/2)

Integrantes:
- Danillo de Paula Carvalho
- Daniel Valinho de Souza
- Luan Soares de Oliveira
- Matheus Marques Brites
- Murilo Bermond

## Sobre o trabalho

O programa faz o cadastro de participantes de atividades de extensão. Cada participante tem matrícula, nome e idade, e a matrícula é o que identifica a pessoa: não dá pra ter duas com a mesma matrícula, mesmo que os nomes sejam diferentes. Os participantes ficam guardados em coleções do Java e podem ser mostrados em duas ordens (por nome e por idade). Quando algo dá errado, como matrícula repetida ou consulta de alguém que não existe, o programa avisa usando exceções.

## Como compilar e rodar

Precisa do JDK 16 ou mais novo, porque usamos o `instanceof` com variável (`obj instanceof Participante p`) no `equals`.

Com todos os arquivos `.java` na mesma pasta:

```
javac *.java
java Main
```

Dá para abrir a pasta em uma IDE (IntelliJ, Eclipse etc.) e rodar a classe `Main` também.

## Arquivos

- `Participante.java`: classe com matrícula, nome e idade.
- `CompararIdadeCrescente.java`: o Comparator que ordena por idade.
- `GerenciadorParticipantes.java`: classe de serviço, onde ficam o cadastro e as consultas.
- `ParticipanteDuplicadoException.java`: exceção para matrícula repetida.
- `ParticipanteNaoEncontradoException.java`: exceção para consulta sem resultado.
- `Main.java`: demonstração do fluxo pedido na atividade.

## Onde está cada coisa pedida

**equals e hashCode**: ficam em `Participante.java`. Os dois usam só a matrícula, então dois participantes com a mesma matrícula são considerados iguais.

**HashSet**: está em `GerenciadorParticipantes.java`, no atributo `participantes`. É a coleção principal do cadastro. No `addParticipante` a gente confere com `contains` se a matrícula já existe antes de adicionar.

**Comparable e TreeSet (ordem natural)**: o `compareTo` está em `Participante.java` e ordena pelo nome; se o nome for igual, desempata pela matrícula. O método `getParticipantesOrdemNatural()` do gerenciador monta um `TreeSet` com os participantes usando essa ordem.

**Comparator e TreeSet (ordem por idade)**: o `CompararIdadeCrescente.java` ordena pela idade, e se a idade for igual usa o `compareTo` (nome e depois matrícula). Isso evita que o `TreeSet` descarte participantes diferentes que só tenham a mesma idade. Esse comparator é usado no atributo `participantesOrdem` do gerenciador.

**Exceções próprias**: `ParticipanteDuplicadoException` e `ParticipanteNaoEncontradoException`, cada uma no seu arquivo.

**throw e throws**: no `GerenciadorParticipantes`. O `addParticipante` declara `throws ParticipanteDuplicadoException` e lança com `throw` quando a matrícula já existe. O `buscarPorMatricula` declara `throws ParticipanteNaoEncontradoException` e lança com `throw` quando percorre tudo e não acha ninguém.

**Propagação**: o método `consultarEExibir` chama o `buscarPorMatricula` e não trata a exceção. Ele só declara `throws ParticipanteNaoEncontradoException` e deixa quem chamou (o `Main`) resolver.

**try/catch**: no `Main.java`. Cada operação está dentro de um try/catch que mostra a mensagem do erro, e o programa continua rodando depois.

## O que o Main demonstra

1. Cadastro de 5 participantes com nomes e idades diferentes.
2. Tentativa de cadastrar uma matrícula que já existe, tratando a `ParticipanteDuplicadoException`.
3. Consulta de uma matrícula que existe, mostrando os dados.
4. Consulta de uma matrícula que não existe, tratando a `ParticipanteNaoEncontradoException`.
5. Lista em ordem alfabética (ordem natural).
6. Lista por idade crescente (Comparator).
