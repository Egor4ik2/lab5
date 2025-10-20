package model;

import java.time.LocalDateTime;

public class Match implements Comparable<Match> {
    private Team homeTeam;
    private Team awayTeam;
    private LocalDateTime matchDateTime;
    private String score;

    public Match(Team homeTeam, Team awayTeam, LocalDateTime matchDateTime, String score) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.matchDateTime = matchDateTime;
        this.score = score;
    }

    public Team getHomeTeam() { return homeTeam; }
    public Team getAwayTeam() { return awayTeam; }
    public LocalDateTime getMatchDateTime() { return matchDateTime; }
    public String getScore() { return score; }

    @Override
    public int compareTo(Match other) {
        return this.matchDateTime.compareTo(other.matchDateTime);
    }

    @Override
    public String toString() {
        return homeTeam.name() + " vs " + awayTeam.name() + " (" + score + ") " + matchDateTime;
    }
}
