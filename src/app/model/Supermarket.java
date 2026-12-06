package app.model;

public class Supermarket extends Donor {
    private static final long serialVersionUID = 1L;

    public Supermarket(String id, String name, String address) {
        super(id, name, address);
    }

    @Override
    public String getType() {
        return "Supermarket";
    }

    @Override
    public String getHandlingNote() {
        return "Periksa keutuhan segel kemasan dan tanggal kedaluwarsa";
    }
}
