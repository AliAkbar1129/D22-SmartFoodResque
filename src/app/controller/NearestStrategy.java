package app.controller;

import app.model.Recipient;
import java.util.Comparator;

public class NearestStrategy extends AbstractAllocationStrategy {

    @Override
    public String getName() {
        return "Jarak Terdekat";
    }

    @Override
    protected Comparator<Recipient> recipientOrder() {
        return Comparator.comparingDouble(Recipient::getDistanceKm)
                .thenComparing(Comparator.comparingDouble(Recipient::priorityScore).reversed());
    }
}
