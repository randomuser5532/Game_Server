import java.io.IOException;
import java.nio.channels.SocketChannel; 

public class Commands {
    public static void stats(SocketChannel client, Client state, String[] args) throws IOException {
        Main.sendMessage(client, state.player.getStats());
        
    }

    void execute(SocketChannel client, Client state) throws IOException {
        Main.sendMessage(client, state.player.getStats());
    }

    public static void sell(SocketChannel client, Client state, String[] args) throws IOException {
        if (args.length == 0) {
            Main.sendMessage(client, "Usage: sell <item>");
            return;
        }

        String item = args[0];

        System.out.println("Client wants to sell: " + item);

        Main.sendMessage(client, "You want to sell " + item);

    }

    public static void purchase(SocketChannel client, Client state, String[] args) throws IOException {
        
        if (args.length == 0) {
            Main.sendMessage(client, "Usage: purchase <item>");
            return;
        }

        String item = args[0];

        System.out.println("Client wants to purchase: " + item);
        Main.sendMessage(client, "You want to purchase: " + item);

    }


}

