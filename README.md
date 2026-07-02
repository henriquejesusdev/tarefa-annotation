# Tarefa Annotation

Projeto Java com uma annotation chamada `Tabela`, usada para informar o nome de uma tabela em uma classe.

## Objetivo

Criar uma annotation chamada `Tabela` que recebe um valor com o nome da tabela.

Exemplo:

```java
@Tabela("clientes")
public class Cliente {
}
```

## Estrutura

```text
tarefa-annotation
+-- src
|   +-- main
|       +-- java
|           +-- br
|               +-- com
|                   +-- tarefa
|                       +-- Main.java
|                       +-- annotation
|                       |   +-- Tabela.java
|                       +-- model
|                           +-- Cliente.java
|                           +-- Produto.java
+-- tarefa-annotation.iml
```

## Annotation

A annotation fica em:

```text
src/main/java/br/com/tarefa/annotation/Tabela.java
```

Ela foi criada com `RetentionPolicy.RUNTIME`, para permitir que o programa leia o valor da annotation durante a execucao.

```java
@Retention(RetentionPolicy.RUNTIME)
public @interface Tabela {
    String value();
}
```

## Como testar

Abra o terminal na pasta raiz do projeto:

```powershell
cd C:\Users\Next\Documents\tarefa-annotation
```

Compile:

```powershell
javac -d out src\main\java\br\com\tarefa\annotation\Tabela.java src\main\java\br\com\tarefa\model\Cliente.java src\main\java\br\com\tarefa\model\Produto.java src\main\java\br\com\tarefa\Main.java
```

Execute:

```powershell
java -cp out br.com.tarefa.Main
```

Saida esperada:

```text
Classe: Cliente
Nome da tabela: clientes
Classe: Produto
Nome da tabela: produtos
```
