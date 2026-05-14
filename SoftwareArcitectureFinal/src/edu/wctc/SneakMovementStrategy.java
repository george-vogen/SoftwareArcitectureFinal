package edu.wctc;

public class SneakMovementStrategy implements MovementStrategy {
    @Override
    public boolean canMove(Maze maze, char direction) {
        if (direction == 'u' || direction == 'd') return false;
        String exits = maze.getCurrentRoomExits();
        return exits.indexOf(Character.toLowerCase(direction)) >= 0;
    }
}
