package model;

public class Player {
    private String firstName;
    private String lastName;
    private PlayerPosition position;
    private int number;

    public Player(String firstName, String lastName, PlayerPosition position, int number) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.number = number;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public PlayerPosition getPosition() {
        return position;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return getFullName() + " (" + position + ", #" + number + ")";
    }
}
