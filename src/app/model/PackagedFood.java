package app.model;

import java.time.Duration;
import java.time.LocalDateTime;

public class PackagedFood extends FoodItem {
    private static final long serialVersionUID = 1L;

    public PackagedFood(String id, String name, int portions, LocalDateTime expiry, Donor donor) {
        super(id, name, portions, expiry, donor);
    }

    @Override
    public String getCategory() {
        return "PACKAGED";
    }

    @Override
    public Duration getMinimumSafeRemaining() {
        return Duration.ofHours(24);
    }
}
