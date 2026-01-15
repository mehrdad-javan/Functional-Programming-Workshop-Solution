package se.lexicon;

import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for processing lists of subscribers using filters and actions.
 */
public class SubscriberProcessor {

    /**
     * Finds and returns all subscribers in the list that match the given filter.
     * @param list The list of subscribers to search.
     * @param filter The filter criteria to apply.
     * @return A new list containing only the matching subscribers.
     */
    public List<Subscriber> findSubscribers(List<Subscriber> list, SubscriberFilter filter) {
        List<Subscriber> result = new ArrayList<>();
        for (Subscriber s : list) {
            if (filter.matches(s)) {
                result.add(s);
            }
        }
        return result;
    }

    /**
     * Applies an action to all subscribers in the list that match the given filter.
     * @param list The list of subscribers to process.
     * @param filter The filter criteria to identify matching subscribers.
     * @param action The action to perform on each matching subscriber.
     * @return A list containing all subscribers that were affected by the action.
     */
    public List<Subscriber> applyToMatching(
            List<Subscriber> list,
            SubscriberFilter filter,
            SubscriberAction action
    ) {
        List<Subscriber> affected = new ArrayList<>();
        for (Subscriber s : list) {
            if (filter.matches(s)) {
                action.run(s);
                affected.add(s);
            }
        }
        return affected;
    }
}
