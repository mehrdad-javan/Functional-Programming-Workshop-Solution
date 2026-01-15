package se.lexicon;

/**
 * Functional interface for performing actions on a subscriber.
 */
@FunctionalInterface
public interface SubscriberAction {
    /**
     * Executes the action on the specified subscriber.
     * @param subscriber The subscriber to perform the action on.
     */
    void run(Subscriber subscriber);
}
