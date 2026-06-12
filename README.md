# Trabalho Acoes

Projeto Java basico para registrar acoes realizadas por um usuario e desfazer a ultima acao inserida.

## Requisitos atendidos

- Inserir uma acao.
- Desfazer a ultima acao.
- Listar as acoes disponiveis para desfazer.
- Informar quando nao houver acoes.
- Utilizar array com tamanho fixo.
- Controlar manualmente a posicao dos elementos.
- Tratar tentativa de desfazer com estrutura vazia.
- Tratar tentativa de inserir com estrutura cheia.

## Estrutura do projeto

- `src/Acao.java`: representa uma acao do usuario.
- `src/HistoricoAcoes.java`: controla o historico usando um array fixo.
- `src/Main.java`: menu principal para interacao no terminal.

## Como compilar

No terminal, dentro da pasta do projeto, execute:

```bash
javac src\*.java
```

## Como executar

Depois da compilacao, execute:

```bash
java -cp src Main
```

## Observacao

O tamanho do historico foi definido como `5` acoes e pode ser alterado na constante `CAPACIDADE_HISTORICO` dentro de `src/Main.java`.
