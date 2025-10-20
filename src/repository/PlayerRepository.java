package repository;

import model.Player;
import java.util.Comparator;

public class PlayerRepository extends GenericRepository<Player> {
    public void sortByNumber() {
        getAll().sort(Comparator.comparingInt(Player::getNumber));
    }

    public void sortByPosition() {
        getAll().sort(Comparator.comparing(p -> p.getPosition().name()));
    }
}
