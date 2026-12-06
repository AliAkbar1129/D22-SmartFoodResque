package app.controller;

import app.model.FoodItem;
import app.model.Recipient;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public abstract class AbstractAllocationStrategy implements DistributionStrategy {

    @Override
    public List<Allocation> allocate(List<FoodItem> items, List<Recipient> recipients, LocalDateTime now) {
        List<FoodItem> eligibleFoods = items.stream()
                .filter(f -> f.isEligible(now))
                .sorted(Comparator.comparingDouble(f -> f.hoursLeft(now)))
                .collect(Collectors.toList());

        List<Recipient> sortedRecipients = new ArrayList<>(recipients);
        sortedRecipients.sort(recipientOrder());

        Map<String, Integer> tempStock = new HashMap<>();
        for (FoodItem f : eligibleFoods) {
            tempStock.put(f.getId(), f.getAvailablePortions());
        }

        Map<String, Integer> tempNeed = new HashMap<>();
        for (Recipient r : sortedRecipients) {
            tempNeed.put(r.getId(), r.getRemainingNeed());
        }

        List<Allocation> allocations = new ArrayList<>();
        for (FoodItem food : eligibleFoods) {
            for (Recipient rec : sortedRecipients) {
                int left = tempStock.getOrDefault(food.getId(), 0);
                int need = tempNeed.getOrDefault(rec.getId(), 0);
                if (left <= 0) {
                    break;
                }
                if (need <= 0) {
                    continue;
                }
                int allocated = Math.min(left, need);
                tempStock.put(food.getId(), left - allocated);
                tempNeed.put(rec.getId(), need - allocated);
                allocations.add(new Allocation(food, rec, allocated));
            }
        }
        return allocations;
    }

    protected abstract Comparator<Recipient> recipientOrder();
}
