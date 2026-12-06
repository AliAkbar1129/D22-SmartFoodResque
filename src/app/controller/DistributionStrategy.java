package app.controller;

import app.model.FoodItem;
import app.model.Recipient;
import java.time.LocalDateTime;
import java.util.List;

public interface DistributionStrategy {
    String getName();

    List<Allocation> allocate(List<FoodItem> items, List<Recipient> recipients, LocalDateTime now);
}
