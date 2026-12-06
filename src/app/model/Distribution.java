package app.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Distribution implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String id;
    private final FoodItem item;
    private final Recipient recipient;
    private final int portions;
    private final LocalDateTime plannedAt;
    private Status status;

    public Distribution(String id, FoodItem item, Recipient recipient, int portions, LocalDateTime plannedAt) {
        this.id = id;
        this.item = item;
        this.recipient = recipient;
        this.portions = portions;
        this.plannedAt = plannedAt;
        this.status = Status.PLANNED;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public FoodItem getItem() {
        return item;
    }

    public Recipient getRecipient() {
        return recipient;
    }

    public int getPortions() {
        return portions;
    }

    public LocalDateTime getPlannedAt() {
        return plannedAt;
    }

    public Status getStatus() {
        return status;
    }
}
