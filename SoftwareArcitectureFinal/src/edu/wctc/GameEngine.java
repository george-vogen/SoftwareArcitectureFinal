package edu.wctc;

import java.util.ArrayList;
import java.util.List;

public class GameEngine {
    private static final GameEngine INSTANCE = new GameEngine();

    private Player player;
    private boolean finished;
    private final List<ScoreObserver> observers = new ArrayList<>();

    private GameEngine() {
        player = new Player();
        finished = false;
    }

    public static GameEngine getInstance() {
        return INSTANCE;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player p) {
        player = p;
    }

    public int getScore() {
        return player.getScore();
    }

    public void addScore(int delta) {
        player.addScore(delta);
        notifyScoreChanged();
    }

    public void addObserver(ScoreObserver o) {
        observers.add(o);
    }

    public void removeObserver(ScoreObserver o) {
        observers.remove(o);
    }

    private void notifyScoreChanged() {
        for (ScoreObserver o : observers) {
            o.scoreChanged(player.getScore());
        }
    }

    public boolean isFinished() {
        return finished;
    }

    public void finishGame() {
        finished = true;
    }
}
