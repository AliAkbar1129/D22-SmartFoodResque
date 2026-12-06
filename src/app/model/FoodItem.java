package app.model;

import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDateTime;

public abstract class FoodItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String id;
    private final String name;
    private final int totalPortions;
    private int availablePortions;
    private final LocalDateTime expiry;
    private final Donor donor;

    protected FoodItem(String id, String name, int portions, LocalDateTime expiry, Donor donor) {
        if (portions <= 0) {
            throw new IllegalArgumentException("Jumlah porsi harus > 0");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama makanan tidak boleh kosong");
        }
        if (expiry == null || donor == null) {
            throw new IllegalArgumentException("Data makanan tidak lengkap");
        }
        this.id = id;
        this.name = name.trim();
        this.totalPortions = portions;
        this.availablePortions = portions;
        this.expiry = expiry;
        this.donor = donor;
    }

    public abstract String getCategory();

    public abstract Duration getMinimumSafeRemaining();

    public boolean isEligible(LocalDateTime now) {
        return availablePortions > 0 && !now.plus(getMinimumSafeRemaining()).isAfter(expiry);
    }

    public boolean isExpired(LocalDateTime now) {
        return !now.isBefore(expiry);
    }

    public double hoursLeft(LocalDateTime now) {
        long minutes = Duration.between(now, expiry).toMinutes();
        return minutes / 60.0;
    }

    public void reserve(int n) throws InsufficientPortionException {
        if (n <= 0) {
            throw new IllegalArgumentException("Jumlah reservasi harus > 0");
        }
        if (n > availablePortions) {
            throw new InsufficientPortionException(
                name + ": diminta " + n + " porsi, tersedia " + availablePortions + " porsi"
            );
        }
        availablePortions -= n;
    }

    public void release(int n) {
        if (n > 0 && availablePortions + n <= totalPortions) {
            availablePortions += n;
        }
    }

    public int drainExpired() {
        int wasted = availablePortions;
        availablePortions = 0;
        return wasted;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTotalPortions() {
        return totalPortions;
    }

    public int getAvailablePortions() {
        return availablePortions;
    }

    public LocalDateTime getExpiry() {
        return expiry;
    }

    public Donor getDonor() {
        return donor;
    }
}
