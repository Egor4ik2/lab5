import model.*;
import repository.TeamRepository;
import repository.PlayerRepository;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        PlayerRepository playerRepo = new PlayerRepository();
        TeamRepository teamRepo = new TeamRepository();

        Player p1 = new Player("John", "Smith", PlayerPosition.FORWARD, 10);
        Player p2 = new Player("Mike", "Dean", PlayerPosition.DEFENDER, 5);
        Player p3 = new Player("Alex", "Fox", PlayerPosition.FORWARD, 7);
        Player p4 = new Player("David", "Miller", PlayerPosition.MIDFIELDER, 8);

        playerRepo.add(p1);
        playerRepo.add(p2);
        playerRepo.add(p3);
        playerRepo.add(p4);

        Team t1 = new Team("Eagles", "Football", List.of(p1, p2, p3, p4));
        Team t2 = new Team("Wolves", "Basketball", List.of(p1, p4));

        teamRepo.add(t1);
        teamRepo.add(t2);

        System.out.println("=== Гравці на позиції FORWARD ===");
        playerRepo.findByPosition(PlayerPosition.FORWARD).forEach(System.out::println);

        System.out.println("\n=== Гравці з номерами від 5 до 8 ===");
        playerRepo.findByNumberRange(5, 8).forEach(System.out::println);

        System.out.println("\n=== Команди виду спорту Football ===");
        teamRepo.findBySport("Football").forEach(System.out::println);

        long start1 = System.nanoTime();
        playerRepo.getAll().stream().forEach(Player::getNumber);
        long end1 = System.nanoTime();

        long start2 = System.nanoTime();
        playerRepo.getAll().parallelStream().forEach(Player::getNumber);
        long end2 = System.nanoTime();

        System.out.println("\nStream: " + (end1 - start1) + " ns");
        System.out.println("ParallelStream: " + (end2 - start2) + " ns");
    }
}
