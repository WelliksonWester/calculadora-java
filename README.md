# Calculadora Java - Testes Unitários com JUnit 5

Este projeto consiste em uma calculadora desenvolvida em **Java**, focada na aplicação de conceitos de Programação Orientada a Objetos (POO) e na validação de fluxos através de Testes Unitários.

## 🚀 Tecnologias Utilizadas

* **Java 17**
* **JUnit 5** (Framework para testes automatizados)
* **Eclipse IDE**

## 🛠️ Estrutura do Projeto

O código está organizado em pacotes para garantir a separação de responsabilidades e facilitar a manutenção:

* `me.wellikson.calculadora.core`: Contém a lógica matemática (`Calculadora.java`) e a classe de execução da aplicação (`CalculadoraApp.java`).
* `me.wellikson.calculadora.test`: Contém a suíte de testes unitários (`CalculadoraTest.java`).

## 🧪 Validação de Testes

Foram realizados testes de cobertura para garantir o funcionamento correto das operações e a robustez do sistema, incluindo:

* **Operações Aritméticas**: Verificação de resultados para soma e divisão.
* **Tratamento de Erros**: Validação do lançamento de `IllegalArgumentException` com a mensagem "Divisão por zero não permitida" ao tentar realizar divisões por zero.

## 🏗️ Como Executar

1. Clone o repositório em sua máquina local.
2. Importe o projeto no Eclipse como um "Existing Java Project".
3. Verifique se o **JUnit 5** está configurado no Classpath do projeto.
4. Execute a classe `CalculadoraApp.java` para interagir com o console ou `CalculadoraTest.java` para validar os requisitos técnicos.

## 👨‍💻 Autor

**[Wellikson Wester Marinho Chagas](https://www.linkedin.com/in/welliksonwester/)**
* Estudante de Engenharia de Software - 4º Semestre (UNIVAG)