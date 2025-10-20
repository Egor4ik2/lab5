package repository;

import model.Team;
import java.util.Comparator;

public class TeamRepository extends GenericRepository<Team> {
    public void sortByPlayerCount() {
        getAll().sort(Comparator.comparingInt(t -> t.players().size()));
    }

    public void sortByNameDesc() {
        getAll().sort(Comparator.comparing(Team::name).reversed());
    }
}
