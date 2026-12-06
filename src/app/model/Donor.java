package app.model;

import java.io.Serializable;

public abstract class Donor implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String id;
    private String name;
    private String address;

    public Donor(String id, String name, String address) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID donor tidak boleh kosong");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama donor tidak boleh kosong");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.address = (address == null) ? "-" : address.trim();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        }
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address != null && !address.trim().isEmpty()) {
            this.address = address.trim();
        }
    }

    public abstract String getType();

    public abstract String getHandlingNote();

    @Override
    public String toString() {
        return id + " - " + name + " (" + getType() + ")";
    }
}
