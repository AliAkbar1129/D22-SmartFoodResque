package app.controller;

import app.model.Recipient;
import java.util.Comparator;

public class PriorityStrategy extends AbstractAllocationStrategy {

    @Override
    public String getName() {
        return "Prioritas Penerima";
    }

    @Override
    protected Comparator<Recipient> recipientOrder() {
        return Comparator.comparingDouble(Recipient::priorityScore).reversed()
                .thenComparingDouble(Recipient::getDistanceKm);
    }
}
