import io.javalin.Javalin;
import picocli.CommandLine;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Properties;

public class TextFileServer implements Runnable{

    public static final String CFG_FILE_PATH = "file.path";
    public static final String CFG_PORT_NUMBER = "server.port";

    // pre load defaults into a Properties map in memory
    private final Properties config = defaultConfig();

    public static void main(String[] args){
        int exitCode = new CommandLine(new TextFileServer()).execute(args);
        if (exitCode != 0){
            System.exit(exitCode);
        }
    }

    // Put @Option methods (no defaultValue needed here)
    // picocli converts the CLI text to a File and calls this method only if -f/--file is passed
    @CommandLine.Option(names = {"-f", "--file"}, description = "Path to text file")
    private void setFile(File file){
        config.setProperty(CFG_FILE_PATH, file.getPath());
    }

    // picocli converts the CLI text to an int and calls this method only if -p/--port is passed in terminal
    @CommandLine.Option(names = {"-p", "--port"}, description = "Port number")
    private void setPort(int port){
        config.setProperty(CFG_PORT_NUMBER, String.valueOf(port));
    }

    // Build the baseline in memory configuration
    private static Properties defaultConfig(){
        Properties props = new Properties();
        props.setProperty(CFG_FILE_PATH, "message.txt");
        props.setProperty(CFG_PORT_NUMBER, "7070");
        return props;
    }


    @Override
    public void run(){
        // 4. Read the final resolved values out of the Properties map
        File file = new File(config.getProperty("file.path"));
        int port = Integer.parseInt(config.getProperty("server.port"));

        try {
            String fileContent = Files.readString(file.toPath());

            Javalin app = Javalin.create();
            app.get("/message", ctx -> ctx.contentType("text/plain; charset=utf-8").result(fileContent));
            app.start(port);

            System.out.println("Serving '" + file.getPath() + "' at http://localhost:" + port + "/message");
        } catch (IOException e) {
            System.err.println("Could not read file: " + file.getAbsolutePath());
        }
    }

    public File getFile(){
        return new File(config.getProperty(CFG_FILE_PATH));
    }

    public int getPort(){
        return Integer.parseInt(config.getProperty(CFG_PORT_NUMBER));
    }
}
