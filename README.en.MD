# terminus3270-automation-simple

Example project demonstrating 3270 screen automation with the Java [`terminus3270`](https://github.com/marcosws/terminus3270) library. Sessions use the FakeS3270 binaries bundled with the project, so the demonstrations do not need to connect to a real mainframe.

## Requirements

- Java and Maven installed
- Maven configured to compile with a Java version compatible with `terminus3270` 1.1.0
- Windows x64 or Linux x64 to run the bundled FakeS3270 binary

## Included examples

- **Balance inquiry** (`CheckBalance`): enters sample credentials, selects the inquiry option, reads screen values by position and label, and navigates back with PF3.
- **Repeatedly named fields** (`RepeatedFields`): finds an option from screen text and fills `Nome:` fields on specific rows using coordinates.

The `ExecutionTerminal3270` entry point runs both flows in sequence. `TESTE` and `1234` are credentials for the local simulation.

## Build and run

From the project root, build with:

```bash
mvn package
```

To run the example, import the Maven project into an IDE (such as Eclipse) and run `com.github.marcosws.terminus3270autsimple.ExecutionTerminal3270` as a Java application. The project does not configure a Maven run plugin.

The examples create an `S3270Session` with the binary path prepared by `ConfigFakeS3270` and use `EmulatorMode.VIEWER_MODE`. The viewer pauses at several points; click **Continue** to advance past each pause. To run without the UI, switch the constructor to `EmulatorMode.HEADLESS_MODE` and remove or adjust the `pauseScript()` calls.

## How FakeS3270 is set up

`ConfigFakeS3270.configSetup()` selects the bundled executable under `src/main/resources/fakes3270/bin/` based on the operating system, copies it to a temporary directory, marks it executable, and sets the Java system property `s3270.path`. The examples pass this path to `S3270Session` and connect to the fake host `fake` on port `23`.

## Using a real emulator or host

The examples also show, in comments, how to create a session with a real executable and connect to a host:

```java
S3270Session session = new S3270Session();
S3270Emulator emulator = new S3270Emulator(session);
emulator.getSession().connect("host", "23");
```

You can also provide emulator process arguments and environment variables through the `S3270Session` constructor, as shown in a commented example in `CheckBalance`. Set the host, port, binary path, and startup options for your environment.

## Operations demonstrated

The flows demonstrate `connect`, `sendTextByLabel`, `tab`, `enter`, `pressPF`, `getTextBeforeField`, `getTextFromField`, positional `getText`, `moveAndSendString`, `asciiScreen`, `pauseScript`, `disconnect`, and `quit`.

See also the Portuguese README: [README.md](README.md).
