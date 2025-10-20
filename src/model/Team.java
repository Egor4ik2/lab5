package model;

import java.util.List;

public record Team(String name, String sport, List<Player> players) {
    @Override
    public String toString() {
        return "Команда: " + name + " (" + sport + "), гравців: " + players.size();
    }
}
