package org.example.scoreboard.domain;

import lombok.Getter;

public class OngoingMatch {

    @Getter
    private final PlayerScore firstPlayerScore;

    @Getter
    private final PlayerScore secondPlayerScore;

    @Getter
    private String winnerName;

    private boolean isTieBreak;

    public OngoingMatch(String firstPlayerName, String secondPlayerName) {
        this.winnerName = null;
        this.isTieBreak = false;
        this.firstPlayerScore = new PlayerScore(firstPlayerName);
        this.secondPlayerScore = new PlayerScore(secondPlayerName);
    }

    public void scorePoint(String playerName) {
        if (winnerName != null) {
            throw new IllegalStateException("Игра уже окончена");
        }

        //TODO проверить имя чтобы было одно из двух

        PlayerScore scorer;
        PlayerScore opponent;

        if (firstPlayerScore.getPlayerName().equals(playerName)) {
            scorer = firstPlayerScore;
            opponent = secondPlayerScore;
        } else {
            scorer = secondPlayerScore;
            opponent = firstPlayerScore;
        }

        if (isTieBreak) {
            scorer.setTieBreakPoints(scorer.getTieBreakPoints() + 1);
            if (scorer.getTieBreakPoints() >= 7 && scorer.getTieBreakPoints() - opponent.getTieBreakPoints() >= 2) {
                winTieBreak(scorer, opponent);
            }
        } else {
            scoreRegularPoint(scorer, opponent);
        }

        if (scorer.getSets() == 2) {
            winnerName = scorer.getPlayerName();
        }
    }

    private void scoreRegularPoint(PlayerScore scorer, PlayerScore opponent) {
        switch (scorer.getPoints()) {
            case Point.ZERO -> scorer.setPoints(Point.FIFTEEN);
            case Point.FIFTEEN -> scorer.setPoints(Point.THIRTY);
            case Point.THIRTY -> scorer.setPoints(Point.FORTY);
            case Point.FORTY -> {
                if (opponent.getPoints() == Point.FORTY) {
                    scorer.setPoints(Point.ADVANTAGE);
                } else if (opponent.getPoints() == Point.ADVANTAGE) {
                    opponent.setPoints(Point.FORTY);
                } else {
                    winGame(scorer, opponent);
                }
            }
            case Point.ADVANTAGE -> winGame(scorer, opponent);
        }

        if (scorer.getGames() >= 6 && (scorer.getGames() - opponent.getGames() >= 2)) {
            winSet(scorer, opponent);
        } else if (scorer.getGames() == 6 && opponent.getGames() == 6) {
            isTieBreak = true;
            scorer.setTieBreakPoints(0);
            opponent.setTieBreakPoints(0);
            scorer.setPoints(null);
            opponent.setPoints(null);
        }
    }

    private void winSet(PlayerScore scorer, PlayerScore opponent) {
        scorer.setSets(scorer.getSets() + 1);
        scorer.setGames(0);
        opponent.setGames(0);
    }

    private void winGame(PlayerScore scorer, PlayerScore opponent) {
        scorer.setGames(scorer.getGames() + 1);
        scorer.setPoints(Point.ZERO);
        opponent.setPoints(Point.ZERO);
    }

    private void winTieBreak(PlayerScore scorer, PlayerScore opponent) {
        isTieBreak = false;
        scorer.setTieBreakPoints(null);
        opponent.setTieBreakPoints(null);

        scorer.setPoints(Point.ZERO);
        opponent.setPoints(Point.ZERO);

        winSet(scorer, opponent);
    }
}
