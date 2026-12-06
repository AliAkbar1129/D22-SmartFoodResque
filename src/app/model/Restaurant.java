package app.model;

public class Restaurant extends Donor {
    private static final long serialVersionUID = 1L;

    public Restaurant(String id, String name, String address) {
        super(id, name, address);
    }

    @Override
    public String getType() {
        return "Restoran";
    }

    @Override
    public String getHandlingNote() {
        return "Simpan hangat >= 60°C, segera distribusikan";
    }
}
