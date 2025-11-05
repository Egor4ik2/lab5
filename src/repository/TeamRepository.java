package repository;

import model.Team;

import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

public class TeamRepository extends GenericRepository<Team> {
    private static final Logger logger = Logger.getLogger(TeamRepository.class.getName());

    public List<Team> findByName(String name) {
        logger.info("Пошук команди за назвою: " + name);
        return items.stream()
                .filter(t -> t.name().equalsIgnoreCase(name))
                .collect(Collectors.toList());
    }

    public List<Team> findBySport(String sport) {
        logger.info("Пошук команд за видом спорту: " + sport);
        return items.stream()
                .filter(t -> t.sport().equalsIgnoreCase(sport))
                .collect(Collectors.toList());
    }
}
