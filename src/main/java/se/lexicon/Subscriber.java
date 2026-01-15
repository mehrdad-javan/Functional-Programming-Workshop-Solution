package se.lexicon;

import java.util.Objects;

/**
 * Represents a subscriber in the system.
 * Contains information about their subscription status, plan, and remaining duration.
 */
public class Subscriber {

    private final int id;
    private String email;
    private Plan plan;
    private boolean active;
    private int monthsRemaining;

    /**
     * Constructs a new Subscriber with the specified details.
     * @param id Unique identifier (must be > 0)
     * @param email Subscriber's email address
     * @param plan Subscription plan (FREE, BASIC, or PRO)
     * @param active Account status
     * @param monthsRemaining Number of months left in the subscription (must be >= 0)
     */
    public Subscriber(int id, String email, Plan plan, boolean active, int monthsRemaining) {
        if (id <= 0) throw new IllegalArgumentException("id must be > 0");
        this.id = id;
        setEmail(email);
        setPlan(plan);
        setActive(active);
        setMonthsRemaining(monthsRemaining);
    }

    public int getId() { return id; }
    public String getEmail() { return email; }
    public Plan getPlan() { return plan; }
    public boolean isActive() { return active; }
    public int getMonthsRemaining() { return monthsRemaining; }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) throw new IllegalArgumentException("Email cannot be null or empty");
        this.email = email.trim();
    }

    public void setPlan(Plan plan) {
        if (plan == null) throw new IllegalArgumentException("Plan cannot be null");
        this.plan = plan;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setMonthsRemaining(int monthsRemaining) {
        if (monthsRemaining < 0) throw new IllegalArgumentException("Months remaining cannot be negative");
        this.monthsRemaining = monthsRemaining;
    }

    /**
     * Increases the remaining subscription period.
     * @param months Number of months to add (must be > 0)
     */
    public void extendMonths(int months) {
        if (months <= 0) throw new IllegalArgumentException("Months to extend must be positive");
        this.monthsRemaining += months;
    }

    /**
     * Marks the subscriber as inactive.
     */
    public void deactivate() {
        this.active = false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        return o instanceof Subscriber s && s.id == id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Subscriber{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", plan=" + plan +
                ", active=" + active +
                ", monthsRemaining=" + monthsRemaining +
                '}';
    }
}
