package repository;

import java.util.*;
import java.util.logging.Logger;

public class GenericRepository<T> {  // прибрали <T extends Comparable<T>>
    private static final Logger logger = Logger.getLogger(GenericRepository.class.getName());
    private final List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
        logger.info("Додано: " + item);
    }

    public void remove(T item) {
        items.remove(item);
        logger.info("Видалено: " + item);
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public void sortByIdentity(Comparator<? super T> comparator, String order) {
        if (order.equalsIgnoreCase("asc")) items.sort(comparator);
        else if (order.equalsIgnoreCase("desc")) items.sort(comparator.reversed());
        logger.info("Виконано сортування за custom identity (" + order + ")");
    }
}
