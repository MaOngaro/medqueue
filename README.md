# 🏥 MedQueue - Sistema de Triagem Hospitalar

O **MedQueue** é uma aplicação Java desenvolvida para gerenciar filas de atendimento médico em ambientes hospitalares, aplicando conceitos essenciais de **Orientação a Objetos** e **Estruturas de Dados**.

---

## 🎯 Funcionalidades

- **Cadastro de Pacientes Comuns**: Inserção de pacientes na fila convencional.
- **Triagem Prioritária**: Inserção de pacientes prioritários (Idosos, Gestantes, PCD) em fila separada.
- **Chamada Inteligente**: Processamento de chamadas garantindo atendimento prioritário antes da fila comum.
- **Menu Interativo**: Interface via terminal construída com `Scanner` e tratamento de buffer de entrada.

---

## 🏛️ Arquitetura e Engenharia de Software

- **`Pessoa`**: Classe abstrata base com atributos encapsulados (`nome`, `cpf`, `idade`).
- **`PacienteNormal` e `PacientePrioritario`**: Subclasses concretas herdando de `Pessoa`.
- **`FilaTriagem`**: Classe gerenciadora contendo duas estruturas `LinkedList` para a lógica de triagem.
- **`App`**: Ponto de entrada da aplicação (`main`) com laço de repetição e menu interativo.

---

## ⚡ Estrutura de Dados e Complexidade (Big-O)

O projeto utiliza a política **FIFO (First In, First Out)** para garantir a ordem de chegada.

| Operação | Estrutura | Complexidade (Pior Caso) |
| :--- | :--- | :--- |
| Enfileirar Paciente (`add`) | `LinkedList` | **O(1)** |
| Desenfileirar Paciente (`poll`) | `LinkedList` | **O(1)** |
| Verificação de Fila Vazia (`isEmpty`) | `LinkedList` | **O(1)** |

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem**: Java (JDK 17+)
- **IDE**: Visual Studio Code
- **Estruturas**: Java Collections Framework (`java.util.LinkedList`, `java.util.Scanner`)
