package model;

public record Coach(String firstName, String lastName, CoachRole role) {
    public String fullName() {
        return firstName + " " + lastName;
    }
}
