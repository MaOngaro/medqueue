# MedQueue - Simulador de Fila de Atendimento com Prioridade

O **MedQueue** é uma aplicação Java de terminal que simula a fila de um atendimento médico, com pacientes comuns e prioritários. Foi desenvolvida como projeto de estudo para praticar **Orientação a Objetos**, **tratamento de exceções** e **Estruturas de Dados**.

---

## Funcionalidades

- **Cadastro de pacientes comuns**: inserção na fila convencional.
- **Cadastro de pacientes prioritários** (idosos, gestantes, PCD): inserção em fila separada.
- **Chamada com prioridade**: a fila prioritária é sempre esvaziada antes da fila comum. Dentro de cada fila, vale a ordem de chegada.
- **Menu interativo** no terminal, com leitura de entrada protegida: letras onde se espera número não derrubam o programa, e idade negativa é recusada com aviso.

---

## Arquitetura

- **`Pessoa`**: classe abstrata base, com atributos encapsulados (`nome`, `cpf`, `idade`). A idade é validada, inclusive na criação do objeto: valor negativo lança `IllegalArgumentException`.
- **`PacienteNormal` e `PacientePrioritario`**: subclasses concretas de `Pessoa`. A prioritária guarda também o tipo de prioridade.
- **`FilaTriagem`**: gerencia as duas filas, declaradas como `Queue` e implementadas com `LinkedList`. Quando não há ninguém para chamar, devolve `null`, e quem decide a mensagem é o `App`.
- **`App`**: ponto de entrada (`main`), com o menu e os métodos auxiliares `exibirMenu` e `lerInteiro`.

---

## Estrutura de Dados e Complexidade (Big-O)

As filas seguem a política **FIFO (First In, First Out)**: quem chega primeiro é atendido primeiro.

| Operação | Estrutura | Complexidade (pior caso) |
| :--- | :--- | :--- |
| Enfileirar paciente (`add`) | `Queue` (`LinkedList`) | **O(1)** |
| Desenfileirar paciente (`poll`) | `Queue` (`LinkedList`) | **O(1)** |
| Verificar fila vazia (`isEmpty`) | `Queue` (`LinkedList`) | **O(1)** |

---

## Decisões de projeto e limitações

- **Prioridade por categoria, não por gravidade clínica.** O projeto simula a prioridade garantida por lei (idosos, gestantes, PCD). Uma triagem hospitalar real classifica por gravidade, com protocolos próprios, e isso está fora do escopo.
- **Risco de inanição.** Se pacientes prioritários chegarem sem parar, os comuns nunca são chamados. A regra atual é simples de propósito, e uma política que alterne as chamadas é uma melhoria possível.
- **Dados em memória.** Nada é gravado em disco: ao encerrar o programa, as filas se perdem.

---

## Tecnologias

- **Linguagem**: Java (JDK 17+)
- **IDE**: Visual Studio Code
- **Estruturas de dados**: `Queue` e `LinkedList` (`java.util`)
- **Entrada de dados**: `Scanner` (`java.util`)

---

## Como rodar

### Pré-requisito

JDK 17 ou superior instalado. Para conferir, rode `java -version` e `javac -version` no terminal.

### Passo a passo

1. Clone o repositório e entre na pasta:

```bash
git clone https://github.com/MaOngaro/medqueue.git
cd medqueue
```

2. Compile o código. Os arquivos compilados vão para a pasta `bin`, que o Git ignora e o próprio `javac` cria:

```bash
javac -encoding UTF-8 -d bin src/*.java
```

3. Execute o programa:

```bash
java -cp bin App
```

## Exemplo de uso

O exemplo cadastra um paciente comum e depois um prioritário. Na chamada, o prioritário é atendido primeiro, mesmo tendo chegado depois. Os dados são fictícios e o menu, que reaparece a cada ação, foi omitido.

```text
Escolha uma opção: 1
Digite o nome do paciente: Carlos
Digite o CPF do paciente: 000.000.000-00
Digite a idade do paciente: 35
Paciente Carlos (CPF: 000.000.000-00) cadastrado com sucesso.

Escolha uma opção: 2
Digite o tipo de prioridade (ex: idoso, gestante, PCD): gestante
Digite o nome do paciente: Ana
Digite o CPF do paciente: 111.111.111-11
Digite a idade do paciente: 28
Paciente Prioritario Ana cadastrado com sucesso.

Escolha uma opção: 3
Atendimento: chamando Ana
```