package edu.wctc;

public class ScoreDisplay implements ScoreObserver {
    @Override
    public void scoreChanged(int newScore) {
        System.out.println("[ScoreDisplay] Score is now: " + newScore);
    }
}
