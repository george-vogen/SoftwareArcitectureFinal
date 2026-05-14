package edu.wctc;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Room {
    private final String id;
    private final String description;
    private final Map<Character, String> exits = new HashMap<>();
    private Item loot;

    public Room(String id, String description) {
        this.id = id;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public void setExit(char dir, String roomId) {
        exits.put(Character.toLowerCase(dir), roomId);
    }

    public Optional<String> getExit(char dir) {
        return Optional.ofNullable(exits.get(Character.toLowerCase(dir)));
    }

    public String getExitsString() {
        if (exits.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (char c : exits.keySet()) {
            if (sb.length() > 0) sb.append(',');
            sb.append(c);
        }
        return sb.toString();
    }

    public void setLoot(Item item) {
        this.loot = item;
    }

    public Item takeLoot() {
        Item tmp = loot;
        loot = null;
        return tmp;
    }

    public boolean hasLoot() {
        return loot != null;
    }

    public String interact(GameEngine engine) {
        // simple interaction increases score
        engine.addScore(5);
        return "You interact with the room. (+5 points)";
    }

    public String exitRoom(GameEngine engine) {
        engine.finishGame();
        return "You exit the maze.";
    }
}
