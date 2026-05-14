package edu.wctc;

public class NormalMovementStrategy implements MovementStrategy {
    @Override
    public boolean canMove(Maze maze, char direction) {
        String exits = maze.getCurrentRoomExits();
        return exits.indexOf(Character.toLowerCase(direction)) >= 0;
    }
}
