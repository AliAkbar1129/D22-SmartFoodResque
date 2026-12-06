package app.model;

public class Orphanage extends Recipient {
    private static final long serialVersionUID = 1L;

    public Orphanage(String id, String name, String address, double distanceKm, int dailyNeed) {
        super(id, name, address, distanceKm, dailyNeed);
    }

    @Override
    public String getType() {
        return "Panti Asuhan";
    }

    @Override
    public int getPriorityWeight() {
        return 5;
    }
}
