package model;

import java.time.LocalDateTime;

public class TrainingSession implements Comparable<TrainingSession> {
    private LocalDateTime sessionDateTime;
    private int duration;
    private Team team;

    public TrainingSession(LocalDateTime sessionDateTime, int duration, Team team) {
        this.sessionDateTime = sessionDateTime;
        this.duration = duration;
        this.team = team;
    }

    public LocalDateTime getSessionDateTime() { return sessionDateTime; }
    public int getDuration() { return duration; }
    public Team getTeam() { return team; }

    @Override
    public int compareTo(TrainingSession other) {
        return this.sessionDateTime.compareTo(other.sessionDateTime);
    }

    @Override
    public String toString() {
        return "Тренування " + team.name() + " (" + duration + " хв) – " + sessionDateTime;
    }
}
