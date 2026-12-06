package app.model;

public class CommunityKitchen extends Recipient {
    private static final long serialVersionUID = 1L;

    public CommunityKitchen(String id, String name, String address, double distanceKm, int dailyNeed) {
        super(id, name, address, distanceKm, dailyNeed);
    }

    @Override
    public String getType() {
        return "Dapur Umum";
    }

    @Override
    public int getPriorityWeight() {
        return 3;
    }
}
