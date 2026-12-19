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

        if (state.player.items.contains(item)) {
            state.player.items.remove(item);
            state.player.addExperience(5);
            state.player.money += 60;
            Main.sendMessage(client, "experience added, money added");
        }

    }

    public static void purchase(SocketChannel client, Client state, String[] args) throws IOException {
        
        if (args.length == 0) {
            Main.sendMessage(client, "Usage: purchase <item>");
            return;
        }

        String item = args[0];

        System.out.println("Client wants to purchase: " + item);
        Main.sendMessage(client, "You want to purchase: " + item);

        if (item.equals("seed")) {
            state.player.items.add("seed");
            state.player.money -= 30;
            Main.sendMessage(client, "Purchased seed");
        }
        else if (item.equals("soil")) {
            state.player.items.add("soil");
            state.player.money -= 10;
            Main.sendMessage(client, "Purchased soil");
        }

    }

    public static void help(SocketChannel client, Client state, String[] args) throws IOException {
        Main.sendMessage(client, "Commands\n");
        Main.sendMessage(client, "Stats: View stats of your account\n");
        Main.sendMessage(client, "Sell: Sell <item name>, for selling an item\n");
        
    }


}

