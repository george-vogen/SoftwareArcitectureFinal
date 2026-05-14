package edu.wctc;

public class Player {
    private final Inventory inventory = new Inventory();
    private int score = 0;

    public Inventory getInventory() {
        return inventory;
    }

    public void addScore(int delta) {
        score += delta;
    }

    public int getScore() {
        return score;
    }
}
