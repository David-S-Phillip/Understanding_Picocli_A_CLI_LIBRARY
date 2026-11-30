import org.junit.jupiter.api.Test;
import picocli.CommandLine;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TextFileServerTest {
    @Test
    void noArgsUsesDefaultConfig(){
        TextFileServer server = new TextFileServer();

        //simulate running with zero CLI arguments
        new CommandLine(server).parseArgs();

        assertEquals(new File("message.txt"), server.getFile());
        assertEquals(7070, server.getPort());
    }

    @Test
    void cliFlagsOverrideDefaultConfig(){
        TextFileServer server = new TextFileServer();

        //simulate passing -f and -p in the terminal
        new CommandLine(server).parseArgs("-f", "other.txt", "-p", "9090");

        assertEquals(new File("other.txt"), server.getFile());
        assertEquals(9090, server.getPort());
    }
}
