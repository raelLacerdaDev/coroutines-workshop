# Corrotinas em Kotlin — ementa do workshop da JetBrains

O curso de quatro horas aborda programação assíncrona em Kotlin, dos fundamentos de suspensão e concorrência até o uso de fluxos de dados.

[Assistir ao workshop no YouTube](https://www.youtube.com/watch?v=2kkvXR-J45E&list=PLfi2W6HuiJypCShL_s3WEkXHw3CnmexLc&index=5)

## Fundamentos das corrotinas

- Funções suspensas e a diferença entre suspender uma corrotina e bloquear uma thread.
- Criação de corrotinas, execução concorrente e espera por resultados com `launch`, `async` e `await`.
- Contexto de execução e escolha de dispatchers para operações de entrada e saída, processamento e tarefas de interface.

## Concorrência estruturada, cancelamento e erros

- Escopos de corrotinas e relação entre corrotinas pai e filhas.
- Ciclo de vida das tarefas e propagação do cancelamento entre corrotinas.
- Cancelamento cooperativo e propagação de exceções em tarefas concorrentes.

## Fluxos assíncronos com Kotlin Flow

- Representação de dados que chegam ao longo do tempo.
- Emissão e coleta de valores com `Flow`.
