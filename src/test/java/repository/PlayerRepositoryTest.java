package test.java.repository;

import model.Player;
import model.PlayerPosition;
import org.junit.jupiter.api.Test;
import repository.PlayerRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerRepositoryTest {

    @Test
    public void testFindByPosition() {
        PlayerRepository repo = new PlayerRepository();
        repo.add(new Player("John", "Smith", PlayerPosition.FORWARD, 10));
        repo.add(new Player("Alex", "Fox", PlayerPosition.DEFENDER, 5));

        List<Player> forwards = repo.findByPosition(PlayerPosition.FORWARD);

        assertEquals(1, forwards.size());
        assertEquals("John Smith", forwards.get(0).getFullName());
    }

    @Test
    public void testFindByNumberRange() {
        PlayerRepository repo = new PlayerRepository();
        repo.add(new Player("Mike", "Dean", PlayerPosition.MIDFIELDER, 7));
        repo.add(new Player("Bob", "King", PlayerPosition.GOALKEEPER, 2));

        List<Player> result = repo.findByNumberRange(5, 10);

        assertEquals(1, result.size());
        assertEquals("Mike Dean", result.get(0).getFullName());
    }
}
