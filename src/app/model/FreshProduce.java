package app.model;

import java.time.Duration;
import java.time.LocalDateTime;

public class FreshProduce extends FoodItem {
    private static final long serialVersionUID = 1L;

    public FreshProduce(String id, String name, int portions, LocalDateTime expiry, Donor donor) {
        super(id, name, portions, expiry, donor);
    }

    @Override
    public String getCategory() {
        return "FRESH";
    }

    @Override
    public Duration getMinimumSafeRemaining() {
        return Duration.ofHours(12);
    }
}
