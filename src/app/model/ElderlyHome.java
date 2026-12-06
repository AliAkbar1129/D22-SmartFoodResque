package app.model;

public class ElderlyHome extends Recipient {
    private static final long serialVersionUID = 1L;

    public ElderlyHome(String id, String name, String address, double distanceKm, int dailyNeed) {
        super(id, name, address, distanceKm, dailyNeed);
    }

    @Override
    public String getType() {
        return "Panti Jompo";
    }

    @Override
    public int getPriorityWeight() {
        return 4;
    }
}
