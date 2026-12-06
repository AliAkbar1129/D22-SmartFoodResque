package app.model;

import java.io.Serializable;

public abstract class Recipient implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String id;
    private String name;
    private String address;
    private double distanceKm;
    private int dailyNeed;
    private int received;

    protected Recipient(String id, String name, String address, double distanceKm, int dailyNeed) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID penerima tidak boleh kosong");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama penerima tidak boleh kosong");
        }
        if (distanceKm < 0) {
            throw new IllegalArgumentException("Jarak tidak boleh negatif");
        }
        if (dailyNeed <= 0) {
            throw new IllegalArgumentException("Kebutuhan harian harus > 0");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.address = (address == null) ? "-" : address.trim();
        this.distanceKm = distanceKm;
        this.dailyNeed = dailyNeed;
        this.received = 0;
    }

    public abstract String getType();

    public abstract int getPriorityWeight();

    public int getRemainingNeed() {
        return Math.max(0, dailyNeed - received);
    }

    public double priorityScore() {
        double needRatio = (dailyNeed > 0) ? ((double) getRemainingNeed() / dailyNeed) : 0.0;
        return (getPriorityWeight() * 10.0) + (needRatio * 10.0);
    }

    public void reserve(int n) throws InsufficientPortionException {
        if (n <= 0) {
            throw new IllegalArgumentException("Jumlah alokasi harus > 0");
        }
        if (n > getRemainingNeed()) {
            throw new InsufficientPortionException(
                name + ": dialokasikan " + n + ", sisa kebutuhan " + getRemainingNeed()
            );
        }
        received += n;
    }

    public void release(int n) {
        if (n > 0) {
            received = Math.max(0, received - n);
        }
    }

    public void resetDaily() {
        received = 0;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public int getDailyNeed() {
        return dailyNeed;
    }

    public int getReceived() {
        return received;
    }
}
