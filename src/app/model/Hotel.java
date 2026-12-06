package app.model;

public class Hotel extends Donor {
    private static final long serialVersionUID = 1L;

    public Hotel(String id, String name, String address) {
        super(id, name, address);
    }

    @Override
    public String getType() {
        return "Hotel";
    }

    @Override
    public String getHandlingNote() {
        return "Pisahkan menu prasmanan dan kemas higienis";
    }
}
