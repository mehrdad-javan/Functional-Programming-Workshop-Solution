package se.lexicon;

import java.util.*;

/**
 * Data Access Object for managing Subscriber persistence in memory.
 */
public class SubscriberDAO {

    /** In-memory storage for subscribers, keyed by their unique ID. */
    private final Map<Integer, Subscriber> store = new LinkedHashMap<>();

    /**
     * Saves a subscriber to the data store. If a subscriber with the same ID already exists, it is overwritten.
     * @param subscriber The subscriber to save.
     */
    public void save(Subscriber subscriber) {
        store.put(subscriber.getId(), subscriber);
    }

    /**
     * Retrieves all subscribers from the data store.
     * @return A list containing all subscribers.
     */
    public List<Subscriber> findAll() {
        return new ArrayList<>(store.values());
    }

    /**
     * Finds a subscriber by their unique ID.
     * @param id The ID to search for.
     * @return An Optional containing the subscriber if found, or empty if not.
     */
    public Optional<Subscriber> findById(int id) {
        return Optional.ofNullable(store.get(id));
    }
}
