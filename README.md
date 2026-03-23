# Calculadora - Padrão Strategy

Projeto demonstrando a implementação do **padrão de projeto Strategy** em Java 25.

Este projeto implementa uma calculadora simples que realiza as quatro operações matemáticas básicas (adição, subtração, multiplicação e divisão) utilizando o padrão de projeto Strategy.

## 🛠️ Tecnologias

- Java 25
- Padrão Strategy

## 💡 Padrão Strategy

O padrão Strategy permite definir uma família de algoritmos, encapsular cada um deles e torná-los intercambiáveis.

- **Strategy**: Interface `MathOperation`
- **Concrete Strategies**: `Addition`, `Subtraction`, `Multiplication`, `Division`
- **Context**: Classe `Calculator`