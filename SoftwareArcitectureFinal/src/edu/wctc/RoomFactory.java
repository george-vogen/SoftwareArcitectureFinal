package edu.wctc;

import java.util.HashMap;
import java.util.Map;

public class RoomFactory {
    public Map<String, Room> createRooms() {
        Map<String, Room> rooms = new HashMap<>();

        Room r1 = new Room("r1", "You are in the entrance room.");
        Room r2 = new Room("r2", "A dim hallway.");
        Room r3 = new Room("r3", "A small chamber with a chest.");

        r1.setExit('e', "r2");
        r2.setExit('w', "r1");
        r2.setExit('e', "r3");
        r3.setExit('w', "r2");

        r3.setLoot(new Item("Gold Coin", 10));

        rooms.put(r1.getId(), r1);
        rooms.put(r2.getId(), r2);
        rooms.put(r3.getId(), r3);

        return rooms;
    }
}
