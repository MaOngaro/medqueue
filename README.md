# MedQueue - Sistema de Triagem Hospitalar

O **MedQueue** é uma aplicação Java desenvolvida para gerenciar filas de atendimento médico em ambientes hospitalares, aplicando conceitos essenciais de **Orientação a Objetos** e **Estruturas de Dados**.

---

## Funcionalidades

- **Cadastro de Pacientes Comuns**: Inserção de pacientes na fila convencional.
- **Triagem Prioritária**: Inserção de pacientes prioritários (Idosos, Gestantes, PCD) em fila separada.
- **Chamada Inteligente**: Processamento de chamadas garantindo atendimento prioritário antes da fila comum.
- **Menu Interativo**: Interface via terminal construída com `Scanner` e tratamento de buffer de entrada.

---

## Arquitetura e Engenharia de Software

- **`Pessoa`**: Classe abstrata base com atributos encapsulados (`nome`, `cpf`, `idade`).
- **`PacienteNormal` e `PacientePrioritario`**: Subclasses concretas herdando de `Pessoa`.
- **`FilaTriagem`**: Classe gerenciadora contendo duas estruturas `LinkedList` para a lógica de triagem.
- **`App`**: Ponto de entrada da aplicação (`main`) com laço de repetição e menu interativo.

---

## Estrutura de Dados e Complexidade (Big-O)

O projeto utiliza a política **FIFO (First In, First Out)** para garantir a ordem de chegada.

| Operação | Estrutura | Complexidade (Pior Caso) |
| :--- | :--- | :--- |
| Enfileirar Paciente (`add`) | `LinkedList` | **O(1)** |
| Desenfileirar Paciente (`poll`) | `LinkedList` | **O(1)** |
| Verificação de Fila Vazia (`isEmpty`) | `LinkedList` | **O(1)** |

---

## Tecnologias

- **Linguagem**: Java (JDK 17+)
- **IDE**: Visual Studio Code
- **Estruturas**: Java Collections Framework (`java.util.LinkedList`, `java.util.Scanner`)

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

O exemplo abaixo cadastra um paciente comum e depois um prioritário. Na chamada, o prioritário é atendido primeiro, mesmo tendo chegado depois. (Os dados são fictícios e o menu, que reaparece a cada ação, foi omitido.)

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