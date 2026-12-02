# ARCA: Arquivo e Registro de Controle de Acesso

Sistema em Java, com menu no terminal, que controla quem entra em cada setor e quem lê ou destrói cada documento do Departamento de Custódia e Controle. Toda tentativa fica registrada em uma trilha de auditoria e os dados ficam em arquivos.

Trabalho final de Programação Orientada a Objetos I (Engenharia de Software, Univille, 2026).

**Equipe:** Kauan Otto Schiefelbein e Kauana Ramm

## Documentação

A documentação completa está em [`docs/index.html`](docs/index.html): tema, descrição do problema, objetivo, requisitos funcionais (RF01 a RF15), diagrama de classes UML e os conceitos de orientação a objetos aplicados.

Com o GitHub Pages ativado (Settings > Pages > Deploy from a branch > `main` e pasta `/docs`), a página fica em `https://USUARIO.github.io/REPOSITORIO/`.

## Como executar

O projeto usa só a biblioteca padrão do Java. Precisa do JDK 17 ou mais recente e foi testado no JDK 21.

**IntelliJ IDEA:** abra a pasta do projeto e execute a classe `Main`.

**Terminal**, na raiz do projeto:

```
javac -d out -sourcepath src src/Main.java
java -cp out Main
```

O programa procura a pasta `dados` no diretório em que é executado.

## Dados de exemplo

O repositório já traz cinco agentes, cinco setores e seis documentos. Para operar o terminal, apresente uma destas matrículas na opção 1:

| Matrícula | Agente | Nível |
| --- | --- | --- |
| 1001 | Helena Prado | 5 - Diretoria |
| 1002 | Caio Brandão | 4 - Ultrassecreto |
| 1003 | Ayla Vasconcelos | 3 - Secreto |
| 1004 | Davi Nogueira | 2 - Reservado |
| 1005 | Marina Teles | 1 - Ostensivo |

O programa regrava os arquivos a cada alteração. Para voltar aos dados de exemplo depois de testar:

```
git restore dados
```

e apague `dados/auditoria.txt`, que é criado na primeira tentativa de acesso e não entra no repositório.

## Estrutura

```
src/
  Main.java                  ponto de entrada
  modelo/                    entidades do domínio
    NivelAutorizacao.java    enum dos cinco níveis
    Operacao.java            enum das operações auditadas
    Restrito.java            interface de tudo o que tem acesso controlado
    Agente.java
    Setor.java
    Documento.java           classe abstrata
    Memorando.java
    RelatorioDeCaso.java
    RegistroAcesso.java      record de uma tentativa de acesso
  persistencia/              leitura e escrita dos arquivos
    RepositorioCsv.java      lê e grava as linhas de um CSV
    RepositorioAgentes.java
    RepositorioSetores.java
    RepositorioDocumentos.java
    Auditoria.java
  servico/
    Departamento.java        regras de acesso e cadastros
  terminal/
    Terminal.java            menu de texto
dados/                       agentes.csv, setores.csv, documentos.csv, auditoria.txt
docs/                        documentação HTML, diagramas e fontes
```

## Diagrama de classes

![Visão geral do diagrama de classes](docs/diagramas/visao-geral.png)

As figuras com atributos e métodos de cada parte estão na documentação e em [`docs/diagramas`](docs/diagramas): [modelo](docs/diagramas/modelo.png), [serviço e terminal](docs/diagramas/servico-terminal.png) e [persistência](docs/diagramas/persistencia.png). Cada figura tem ao lado o arquivo `.mmd` com a fonte em Mermaid.
