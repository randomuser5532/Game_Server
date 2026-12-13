import java.util.ArrayList; 

public class Player {
    public String name; 
    public String passwordHash; 
    public int roomID;
    public ArrayList<String> items; 
    public int money; 
    public int exp = 0; 
    public int level = 0; 

    public Player(String name) {
        this.name = name; 
        this.roomID = 1;
        this.items = new ArrayList<>();
        this.money = 100; 

    }

    public String getStats() {
        return 
        "Name: " + this.name + "\r\n"
        + "Room ID: " + this.roomID + "\r\n"
        + "Money: " + this.money + "\r\n"
        + "Experience: " + this.exp + "\r\n"
        + "Level: " + this.level + "\r\n"
        + "Items: " + this.items;
    }

}
