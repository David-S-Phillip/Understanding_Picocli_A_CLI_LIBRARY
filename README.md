# TextFileServer — Picocli, Properties & Javalin Sandbox

A minimal Java CLI and HTTP server built from scratch to isolate and verify how `picocli`, `java.util.Properties`, `Javalin`, `JUnit 5`, and the Maven Shade plugin work together.


This project helped me understand how to use the third-party CLI library Picocli alongside Javalin. Through building it, I learned that starting a configurable server happens in two distinct stages: parsing command-line arguments into an in-memory configuration first, and then starting the server. I also implemented fallback defaults using Java Properties so the application runs cleanly when no arguments are passed instead of crashing.

## What This Sandbox Demonstrates

- **CLI Parsing (`picocli` + `Runnable`):** Uses `@CommandLine.Option` on private setter methods (`-f`/`--file` and `-p`/`--port`) to intercept terminal arguments and execute `run()` automatically via `CommandLine.execute(args)`.
- **Layered Configuration (`Properties`):** Initializes default settings in memory (`file.path=message.txt`, `server.port=7070`) and overrides them when CLI flags are supplied.
- **HTTP Endpoint (`Javalin`):** Reads a local text file as UTF-8 and serves its contents over `GET /message` with `text/plain; charset=utf-8` headers.
- **Isolated Unit Testing (`JUnit 5`):** Verifies default configuration and CLI flag overrides using `CommandLine.parseArgs(...)` and getter methods without starting the HTTP server.
- **Executable Fat JAR (`maven-shade-plugin`):** Bundles dependencies and configures `Main-Class` in `META-INF/MANIFEST.MF` so the app runs standalone via `java -jar`.

## Tech Stack

- Java 17 & Maven
- Picocli `4.7.6`
- Javalin `6.1.3` & SLF4J Simple `2.0.12`
- JUnit Jupiter `5.14.3`

## Running & Testing

1. **Run unit tests:**
   ```bash
   mvn test
   ```
   
2. Package the executable JAR:
```bash
mvn clean package
```

3. Run with default settings (message.txt on port 7070)
```bash
java -jar target/Understanding_Picocli-1.0-SNAPSHOT.jar
```

4. Run with custom CLI Option
```bash
java -jar target/Understanding_Picocli-1.0-SNAPSHOT.jar --file message.txt --port 1234
```

5. Query the endpoint 
```bash 
curl http://localhost:1234/message
```