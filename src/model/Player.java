package model;

public class Player implements Comparable<Player> {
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

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public PlayerPosition getPosition() { return position; }
    public int getNumber() { return number; }

    @Override
    public int compareTo(Player other) {
        return this.lastName.compareToIgnoreCase(other.lastName);
    }

    @Override
    public String toString() {
        return number + " " + firstName + " " + lastName + " - " + position;
    }
}
