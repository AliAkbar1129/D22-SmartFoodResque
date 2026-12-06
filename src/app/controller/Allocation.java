package app.controller;

import app.model.FoodItem;
import app.model.Recipient;

public class Allocation {
    private final FoodItem item;
    private final Recipient recipient;
    private final int portions;

    public Allocation(FoodItem item, Recipient recipient, int portions) {
        this.item = item;
        this.recipient = recipient;
        this.portions = portions;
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
}
