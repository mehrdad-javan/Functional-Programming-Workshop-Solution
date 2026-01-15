package se.lexicon;

/**
 * Static factory class for common Subscriber filters and actions.
 */
public final class Rules {
    private Rules() {}

    /**
     * Matches subscribers whose account is active.
     */
    public static SubscriberFilter isActive() {
        return s -> s.isActive();
    }

    /**
     * Matches subscribers with 0 or 1 month remaining on their subscription.
     */
    public static SubscriberFilter isExpiring() {
        return s -> s.getMonthsRemaining() <= 1;
    }

    /**
     * Matches subscribers who are both active and have an expiring subscription.
     */
    public static SubscriberFilter isActiveAndExpiring() {
        return s -> s.isActive() && s.getMonthsRemaining() <= 1;
    }

    /**
     * Matches subscribers based on a specific subscription plan.
     * @param plan The plan to match.
     */
    public static SubscriberFilter hasPlan(Plan plan) {
        return s -> s.getPlan() == plan;
    }

    /**
     * Matches subscribers with a paid plan (BASIC or PRO).
     */
    public static SubscriberFilter isPaying() {
        return s -> s.getPlan() == Plan.BASIC || s.getPlan() == Plan.PRO;
    }

    /**
     * Creates an action that increases a subscriber's remaining months.
     * @param monthsToAdd Number of months to add.
     * @throws IllegalArgumentException if monthsToAdd is <= 0.
     */
    public static SubscriberAction extendBy(int monthsToAdd) {
        if (monthsToAdd <= 0) {
            throw new IllegalArgumentException("monthsToAdd must be > 0");
        }
        return s -> s.setMonthsRemaining(s.getMonthsRemaining() + monthsToAdd);
    }

    /**
     * Creates an action that deactivates a subscriber.
     */
    public static SubscriberAction deactivate() {
        return s -> s.setActive(false);
    }

    /**
     * Combines two filters with logical AND.
     */
    public static SubscriberFilter and(SubscriberFilter a, SubscriberFilter b) {
        return s -> a.matches(s) && b.matches(s);
    }
}
