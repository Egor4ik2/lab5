import model.*;
import repository.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) throws Exception {
        setupLogger();

        Player p1 = new Player("Іван", "Коваль", PlayerPosition.DEFENDER, 5);
        Player p2 = new Player("Олег", "Мельник", PlayerPosition.FORWARD, 9);
        Player p3 = new Player("Петро", "Сидоренко", PlayerPosition.GOALKEEPER, 1);

        Team team = new Team("Чернівці FC", "Football", List.of(p1, p2, p3));
        Coach coach = new Coach("Сергій", "Іванчук", CoachRole.HEAD_COACH);

        System.out.println("🏆 Команда: " + team);
        System.out.println("👨‍🏫 Тренер: " + coach);
        System.out.println("Гравці:");
        team.players().forEach(System.out::println);

        Match match = new Match(team, new Team("Львів United", "Football", List.of()),
                LocalDateTime.now(), "2:1");
        System.out.println("\n⚽ Матч: " + match);

        TrainingSession session = new TrainingSession(LocalDateTime.now().plusDays(1), 90, team);
        System.out.println("\n💪 " + session);

        PlayerRepository repo = new PlayerRepository();
        repo.add(p1); repo.add(p2); repo.add(p3);

        System.out.println("\nСортування за номером:");
        repo.sortByNumber();
        repo.getAll().forEach(System.out::println);

        logger.info("Програма виконана успішно!");
    }

    private static void setupLogger() throws Exception {
        FileHandler fh = new FileHandler("log.txt", true);
        fh.setFormatter(new SimpleFormatter());
        Logger.getLogger("").addHandler(fh);
    }
}
