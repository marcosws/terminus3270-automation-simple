# terminus3270-automation-simple

English version: [README.en.MD](README.en.MD).

Projeto de exemplo que demonstra automação de telas 3270 com a biblioteca Java [`terminus3270`](https://github.com/marcosws/terminus3270). As sessões usam o FakeS3270 incluído nos recursos do projeto, portanto os fluxos de demonstração não precisam se conectar a um mainframe real.

## Requisitos

- Java e Maven instalados
- Maven configurado para compilar com uma versão Java compatível com `terminus3270` 1.1.0
- Windows x64 ou Linux x64 para executar o FakeS3270 empacotado

## Exemplos incluídos

- **Consulta de saldo** (`CheckBalance`): entra com usuário e senha de exemplo, escolhe a opção de consulta, lê valores da tela por posição e por rótulo e retorna pelas teclas PF3.
- **Campos com nomes repetidos** (`RepeatedFields`): localiza a opção pelo texto da tela e preenche campos `Nome:` em linhas específicas usando coordenadas.

O ponto de entrada `ExecutionTerminal3270` executa os dois fluxos em sequência. As credenciais `TESTE` e `1234` são dados da simulação local.

## Compilar e executar

Na raiz do projeto, compile com:

```bash
mvn package
```

Para executar, importe o projeto Maven na IDE (por exemplo, Eclipse) e rode `com.github.marcosws.terminus3270autsimple.ExecutionTerminal3270` como uma aplicação Java. O projeto não configura um plugin Maven de execução.

Os exemplos criam `S3270Session` com o caminho do binário preparado por `ConfigFakeS3270` e usam `EmulatorMode.VIEWER_MODE`. O viewer pode pausar em vários pontos; clique em **Continue** para avançar cada pausa. Para rodar sem a interface, altere o construtor para `EmulatorMode.HEADLESS_MODE` e remova ou ajuste as chamadas a `pauseScript()`.

## Como o FakeS3270 é preparado

`ConfigFakeS3270.configSetup()` seleciona o executável incluído em `src/main/resources/fakes3270/bin/` de acordo com o sistema operacional, copia-o para um diretório temporário, marca-o como executável e define a propriedade Java `s3270.path`. Os exemplos passam esse caminho a `S3270Session` e conectam ao host fictício `fake` na porta `23`.

## Usar com um emulador ou host real

Os exemplos mostram também, em comentários, como criar uma sessão com o executável real e conectar a um host:

```java
S3270Session session = new S3270Session();
S3270Emulator emulator = new S3270Emulator(session);
emulator.getSession().connect("host", "23");
```

Também é possível fornecer argumentos e variáveis de ambiente ao processo do emulador pelo construtor de `S3270Session`, como no exemplo comentado em `CheckBalance`. Ajuste host, porta, caminho do binário e opções de inicialização ao seu ambiente.

## Operações ilustradas

Os fluxos mostram exemplos de `connect`, `sendTextByLabel`, `tab`, `enter`, `pressPF`, `getTextBeforeField`, `getTextFromField`, `getText` por posição, `moveAndSendString`, `asciiScreen`, `pauseScript`, `disconnect` e `quit`.

