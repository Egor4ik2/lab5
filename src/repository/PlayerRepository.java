package repository;

import model.Player;
import model.PlayerPosition;

import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class PlayerRepository extends GenericRepository<Player> {
    private static final Logger logger = Logger.getLogger(PlayerRepository.class.getName());

    public List<Player> findByPosition(PlayerPosition position) {
        logger.info("Пошук гравців за позицією: " + position);
        return items.stream()
                .filter(p -> p.getPosition() == position)
                .collect(Collectors.toList());
    }

    public List<Player> findByNumberRange(int min, int max) {
        logger.info("Пошук гравців за номером у діапазоні: " + min + "-" + max);
        return items.stream()
                .filter(p -> p.getNumber() >= min && p.getNumber() <= max)
                .collect(Collectors.toList());
    }
}
