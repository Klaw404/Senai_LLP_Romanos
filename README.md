# Romano para Inteiro (LeetCode)

Solução em Java para o problema "Roman to Integer" do LeetCode. O programa recebe uma string contendo um número romano e faz a conversão para o nosso sistema numérico (algarismos arábicos).

# Como funciona a lógica

A conversão lê o texto da esquerda para a direita. A regra principal é comparar o caractere atual com o próximo:

* Se o valor atual for maior ou igual ao próximo, ele é somado (ex: VI -> 5+1=6).

* Se o valor atual for menor que o próximo, ele é subtraído (ex: IV -> −1+5=4).

## Como rodar o projeto

Você precisa ter o Java JDK instalado na sua máquina.

1. Compile o arquivo:
    ```Bash

    javac RomanoParaInt.java
    ```

    Execute passando o argumento direto pelo terminal:
    ```Bash

    java RomanoParaInt MCMXCIV

        Saída: 1994
    ```
    Ou execute de forma interativa (digitando no teclado):
    ```Bash

    java RomanoParaInt
    ```
 O terminal vai pausar e exibir: **Informe o algarismo:**
    

**Nota:** O código trata o texto com **.toUpperCase()**, então você pode digitar tanto **mcmxciv** quanto **MCMXCIV**.
## Tabela de valores suportados

* I: 1

* V: 5

* X: 10

* L: 50

* C: 100

* D: 500

* M: 1000