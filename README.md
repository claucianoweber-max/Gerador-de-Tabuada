## → Classe Geradora de Tabuada
---
### → É uma classe simples em Java que gera e exibe a tabuada de 1 a 10 para qualquer número inteiro informado pelo usuário.
Ela utiliza entrada via teclado (Scanner), laços de repetição (for) e tratamento de exceções para garantir a execução segura.
---
### → Funcionalidades

→ Solicita ao usuário um número inteiro.

→ Gera automaticamente a tabuada de 1 a 10.

→ Exibe os cálculos no formato número x fator = resultado.

→ Trata erros de entrada quando o valor digitado não é um número inteiro.

→ Fecha o objeto Scanner corretamente ao final da execução.

### → Funcionamento

Solicita ao usuário que insira um número inteiro.

Valor é lido com Scanner e armazenado em uma variável.

Laço for percorre de 1 até 10, multiplicando o número informado por cada valor do intervalo.

Resultado de cada multiplicação é exibido no terminal.

Se for digitado algo inválido (como letras ou símbolos), a classe mostra uma mensagem de erro amigável.

 ### → Exemplo de Execução

Entrada:

Digite um número inteiro para gerar a tabuada: 8

Saída:

Tabuada de 8:

8 x 1 = 8

8 x 2 = 16

8 x 3 = 24

8 x 4 = 32

8 x 5 = 40

8 x 6 = 48

8 x 7 = 56

8 x 8 = 64

8 x 9 = 72

8 x 10 = 80


Caso digitar algo inválido:

Erro: Entrada inválida. Por favor, digite um número inteiro.

### → Tecnologias

Linguagem: Java 8 ou superior

Bibliotecas: java.util.Scanner

Estruturas de controle: try-catch-finally, for

### → Como Executar

Salve o código com o nome:

ClassGeradorDeTabuada.java

Compile a classe com VsCode ou similar para java:

javac ClassGeradorDeTabuada.java


Execute:

java ClassGeradorDeTabuada

### →  Licença

Está classe é de uso livre para fins educacional.
Sinta-se à vontade para modificar, estudar e compartilhar.
