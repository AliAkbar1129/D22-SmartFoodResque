package app.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Donation implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String id;
    private final Donor donor;
    private final LocalDateTime createdAt;
    private final List<FoodItem> items = new ArrayList<>();

    public Donation(String id, Donor donor, LocalDateTime createdAt) {
        this.id = id;
        this.donor = donor;
        this.createdAt = createdAt;
    }

    public void addItem(FoodItem item) {
        if (item != null) {
            items.add(item);
        }
    }

    public List<FoodItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public int getTotalPortions() {
        return items.stream().mapToInt(FoodItem::getTotalPortions).sum();
    }

    public String getId() {
        return id;
    }

    public Donor getDonor() {
        return donor;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
