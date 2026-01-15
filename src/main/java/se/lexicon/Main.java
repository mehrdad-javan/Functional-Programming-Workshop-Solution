package se.lexicon;

import java.util.List;

/**
 * Main entry point for the Subscription Management System demonstration.
 */
public class Main {

    /**
     * Executes the demonstration of subscriber management logic.
     */
    void main() {
        // Initialize Data Access Object and seed with some data
        SubscriberDAO dao = new SubscriberDAO();
        dao.save(new Subscriber(11, "anders@demo.com", Plan.FREE, true, 10));
        dao.save(new Subscriber(12, "bjorn@demo.com", Plan.BASIC, true, 11));
        dao.save(new Subscriber(13, "carl@demo.com", Plan.PRO, true, 15));
        dao.save(new Subscriber(14, "david@demo.com", Plan.FREE, false, 10));

        List<Subscriber> all = dao.findAll();

        SubscriberProcessor processor = new SubscriberProcessor();

        // Demonstrate filtering
        IO.println("Active: " + processor.findSubscribers(all, Rules.isActive()));
        IO.println("Expiring: " + processor.findSubscribers(all, Rules.isExpiring()));
        IO.println("Active & Expiring: " + processor.findSubscribers(all, Rules.isActiveAndExpiring()));

        // Scenario: Extend subscriptions for active paying subscribers with expiring subs
        IO.println("\nExtending subscriptions for active paying subscribers with expiring plans...");
        processor.applyToMatching(
                all,
                Rules.and(Rules.isActive(), Rules.and(Rules.isPaying(), Rules.isExpiring())),
                Rules.extendBy(3)
        );

        // Scenario: Deactivate expired free subscribers (monthsRemaining == 0)
        IO.println("Deactivating expired free subscribers...");
        processor.applyToMatching(
                all,
                Rules.and(Rules.hasPlan(Plan.FREE), s -> s.getMonthsRemaining() == 0),
                Rules.deactivate()
        );

        // Print final state
        IO.println("\nFinal subscriber state:");
        all.forEach(s -> IO.println(s));
    }
}
