# Laboratório de Programação II - Java

Este repositório reúne as atividades desenvolvidas na disciplina **Laboratório de Programação II**, utilizando a linguagem Java.

## Tecnologias utilizadas

- Java 19
- Visual Studio Code
- Extensão Java da Microsoft

## Objetivos da disciplina

- Praticar lógica de programação.
- Trabalhar com entrada e saída de dados.
- Utilizar estruturas de controle e repetição.
- Manipular vetores e matrizes.
- Aplicar os princípios da programação orientada a objetos.
- Resolver problemas por meio de classes, herança, classes abstratas e polimorfismo.

## Estrutura do repositório

```text
atividades_progII/
├── lista01/
├── lista02/
├── lista03/
├── lista04/
├── lista05/
├── lista06/
└── README.md
```

### Conteúdo das listas

| Lista | Conteúdo |
|---|---|
| lista01 | Estruturas básicas, entrada e saída e primeiros exercícios |
| lista02 | Estruturas de controle e resolução de problemas |
| lista03 | Repetições, cálculos e processamento de dados |
| lista04 | Classes, objetos e fundamentos da programação orientada a objetos |
| lista05 | Herança, classes abstratas e polimorfismo |
| lista06 | Coleções, matrizes e exercícios com estruturas de dados |

Os nomes dos exercícios estão relacionados aos problemas propostos em cada atividade.

## Pré-requisitos

Instale:

- [Java 19 JDK](https://jdk.java.net/19/)
- [Visual Studio Code](https://code.visualstudio.com/)
- [Extension Pack for Java](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack)

No terminal, confirme a instalação do Java e do compilador:

```bash
java -version
javac -version
```

## Como executar

### Pelo terminal

Entre no diretório do exercício e execute os comandos:

```bash
cd lista01
javac combinador.java
java combinador
```

Substitua `combinador.java` e `combinador` pelo arquivo e pela classe que possuem o `public static void main`.

Se um arquivo estiver organizado em pacotes, execute a classe pelo nome completo do pacote:

```bash
javac Caminho/Da/Pasta/Classe.java
java nome.do.pacote.Classe
```

### Pelo VS Code

1. Abra o arquivo Java desejado.
2. Aguarde o carregamento da extensão Java.
3. Clique em **Run Java** acima do método `main`.
4. Informe os dados solicitados pelo exercício no terminal.

## Convenção dos exercícios

Normalmente, cada arquivo Java contém:

- Um método `main`.
- A classe principal vinculada ao exercício.
- Declarações de entrada e saída.
- Classes auxiliares, quando necessárias.

O nome da classe pública precisa corresponder ao nome do arquivo `.java`, por exemplo:

```java
public class combinador {
    public static void main(String[] args) {
        // código do exercício
    }
}
```

Nesse caso, o arquivo deve se chamar `combinador.java`.