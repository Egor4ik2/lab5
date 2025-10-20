package model;

public record Coach(String firstName, String lastName, CoachRole role) {
    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + role + ")";
    }
}
