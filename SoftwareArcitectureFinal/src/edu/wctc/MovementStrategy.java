package edu.wctc;

public interface MovementStrategy {
    boolean canMove(Maze maze, char direction);
}
