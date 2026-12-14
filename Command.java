import java.io.IOException;
import java.nio.channels.SocketChannel;

@FunctionalInterface
public interface Command {
    void execute(SocketChannel client, Client state, String[] args) throws IOException;
}