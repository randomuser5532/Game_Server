import java.util.ArrayList; 

public class Player {
    public String name; 
    public String passwordHash; 
    public int roomID;
    public ArrayList<String> items; 
    public int money; 
    public int exp = 0; 
    public int level = 0; 
    public boolean isAdmin = false; 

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
        + "Items: " + this.items + "\r\n"
        + "Admin: " + this.isAdmin + "\r\n";
    }

    public int getRequiredExp() {
        if (level <= 15) {
            return 2 * level + 7;
        }
        else if (level <= 30) {
            return 5 * level - 38; 
        }
        else {
            return 9 * level - 158; 
        }
    }

    public void addExperience(int amount) {
        exp += amount; 

        while (exp >= getRequiredExp()) {
            exp -= getRequiredExp();
            level++; 
        }
    }

    public String outputStats() {
        return "inside output stats";
    }

}
