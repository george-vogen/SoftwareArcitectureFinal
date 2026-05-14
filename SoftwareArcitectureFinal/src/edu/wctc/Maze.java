package edu.wctc;

import java.util.Map;

public class Maze {
    private final GameEngine engine = GameEngine.getInstance();
    private final Map<String, Room> rooms;
    private String currentRoomId;
    private MovementStrategy movementStrategy;

    public Maze() {
        RoomFactory factory = new RoomFactory();
        this.rooms = factory.createRooms();
        this.currentRoomId = "r1";
        this.movementStrategy = new NormalMovementStrategy();
        engine.setPlayer(new Player());
        engine.addObserver(new ScoreDisplay()); // register observer
    }

    public boolean isFinished() {
        return engine.isFinished();
    }

    public String getCurrentRoomDescription() {
        return rooms.get(currentRoomId).getDescription();
    }

    public String getCurrentRoomExits() {
        return rooms.get(currentRoomId).getExitsString();
    }

    public boolean move(char dir) {
        dir = Character.toLowerCase(dir);
        if (!movementStrategy.canMove(this, dir)) return false;
        Room current = rooms.get(currentRoomId);
        return current.getExit(dir).map(nextId -> {
            currentRoomId = nextId;
            return true;
        }).orElse(false);
    }

    public void setMovementStrategy(MovementStrategy strategy) {
        this.movementStrategy = strategy;
    }

    public String interactWithCurrentRoom() {
        return rooms.get(currentRoomId).interact(engine);
    }

    public String lootCurrentRoom() {
        Room r = rooms.get(currentRoomId);
        if (!r.hasLoot()) return "Nothing to loot.";
        Item it = r.takeLoot();
        engine.getPlayer().getInventory().add(it);
        engine.addScore(it.getValue());
        return "You looted: " + it;
    }

    public String exitCurrentRoom() {
        return rooms.get(currentRoomId).exitRoom(engine);
    }

    public Inventory getPlayerInventory() {
        return engine.getPlayer().getInventory();
    }

    public int getPlayerScore() {
        return engine.getScore();
    }
}
