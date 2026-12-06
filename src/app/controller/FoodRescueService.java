package app.controller;

import app.model.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class FoodRescueService implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Map<String, Donor> donors = new LinkedHashMap<>();
    private final Map<String, Recipient> recipients = new LinkedHashMap<>();
    private final Map<String, Donation> donations = new LinkedHashMap<>();
    private final List<FoodItem> stock = new ArrayList<>();
    private final List<Distribution> distributions = new ArrayList<>();

    private LocalDateTime now;
    private int wastedPortions = 0;
    private int donationSeq = 1;
    private int foodSeq = 1;
    private int distSeq = 1;

    public FoodRescueService() {
        this.now = LocalDateTime.of(2026, 12, 2, 20, 0);
    }

    public FoodRescueService(LocalDateTime initialTime) {
        this.now = initialTime;
    }

    public void registerDonor(Donor donor) {
        if (donor == null) {
            throw new IllegalArgumentException("Data donor tidak valid");
        }
        if (donors.containsKey(donor.getId())) {
            throw new IllegalArgumentException("ID donor sudah terdaftar: " + donor.getId());
        }
        donors.put(donor.getId(), donor);
    }

    public void registerRecipient(Recipient recipient) {
        if (recipient == null) {
            throw new IllegalArgumentException("Data penerima tidak valid");
        }
        if (recipients.containsKey(recipient.getId())) {
            throw new IllegalArgumentException("ID penerima sudah terdaftar: " + recipient.getId());
        }
        recipients.put(recipient.getId(), recipient);
    }

    public Donation startDonation(String donorId) throws DataNotFoundException {
        Donor donor = donors.get(donorId);
        if (donor == null) {
            throw new DataNotFoundException("Donor dengan ID '" + donorId + "' tidak ditemukan");
        }
        String id = String.format("DN%03d", donationSeq++);
        Donation donation = new Donation(id, donor, now);
        donations.put(id, donation);
        return donation;
    }

    public FoodItem addFood(String donationId, String category, String name, int portions, LocalDateTime expiry)
            throws DataNotFoundException, FoodExpiredException {
        Donation donation = donations.get(donationId);
        if (donation == null) {
            throw new DataNotFoundException("Donasi dengan ID '" + donationId + "' tidak ditemukan");
        }
        String foodId = String.format("FD%03d", foodSeq++);
        FoodItem item = createFoodItem(foodId, category, name, portions, expiry, donation.getDonor());

        if (!item.isEligible(now)) {
            throw new FoodExpiredException(
                name + " ditolak karena sisa waktu kurang dari batas aman ("
                + item.getMinimumSafeRemaining().toHours() + " jam)"
            );
        }

        donation.addItem(item);
        stock.add(item);
        return item;
    }

    private FoodItem createFoodItem(String id, String category, String name, int portions,
                                    LocalDateTime expiry, Donor donor) {
        if (category == null) {
            throw new IllegalArgumentException("Kategori makanan tidak boleh kosong");
        }
        switch (category.trim().toUpperCase()) {
            case "COOKED":
                return new CookedFood(id, name, portions, expiry, donor);
            case "FRESH":
                return new FreshProduce(id, name, portions, expiry, donor);
            case "PACKAGED":
                return new PackagedFood(id, name, portions, expiry, donor);
            default:
                throw new IllegalArgumentException("Kategori makanan tidak dikenal: " + category);
        }
    }

    public List<Distribution> planDistribution(DistributionStrategy strategy) throws InsufficientPortionException {
        if (strategy == null) {
            throw new IllegalArgumentException("Strategi distribusi tidak boleh kosong");
        }
        List<Allocation> plan = strategy.allocate(stock, new ArrayList<>(recipients.values()), now);
        List<Distribution> created = new ArrayList<>();

        for (Allocation alloc : plan) {
            alloc.getItem().reserve(alloc.getPortions());
            alloc.getRecipient().reserve(alloc.getPortions());
            String distId = String.format("DS%03d", distSeq++);
            Distribution dist = new Distribution(distId, alloc.getItem(), alloc.getRecipient(), alloc.getPortions(), now);
            distributions.add(dist);
            created.add(dist);
        }
        return created;
    }

    public void confirmDelivery(String distributionId)
            throws DataNotFoundException, FoodExpiredException {
        Distribution dist = findDistribution(distributionId);
        if (dist.getStatus() != Status.PLANNED) {
            throw new IllegalStateException("Distribusi " + distributionId + " tidak berstatus PLANNED");
        }
        if (dist.getItem().isExpired(now)) {
            dist.getItem().release(dist.getPortions());
            dist.getRecipient().release(dist.getPortions());
            dist.setStatus(Status.CANCELLED);
            writeOffExpired();
            throw new FoodExpiredException(
                "Pengiriman dibatalkan otomatis karena " + dist.getItem().getName() + " telah kedaluwarsa"
            );
        }
        dist.setStatus(Status.DELIVERED);
    }

    public void cancelDistribution(String distributionId) throws DataNotFoundException {
        Distribution dist = findDistribution(distributionId);
        if (dist.getStatus() != Status.PLANNED) {
            throw new IllegalStateException("Distribusi " + distributionId + " tidak dapat dibatalkan (status: " + dist.getStatus() + ")");
        }
        dist.getItem().release(dist.getPortions());
        dist.getRecipient().release(dist.getPortions());
        dist.setStatus(Status.CANCELLED);
    }

    public int writeOffExpired() {
        int newlyWasted = 0;
        for (FoodItem item : stock) {
            if (item.isExpired(now) && item.getAvailablePortions() > 0) {
                newlyWasted += item.drainExpired();
            }
        }
        wastedPortions += newlyWasted;
        return newlyWasted;
    }

    public void advanceHours(int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Penambahan jam simulasi harus > 0");
        }
        now = now.plusHours(hours);
        writeOffExpired();
    }

    private Distribution findDistribution(String id) throws DataNotFoundException {
        for (Distribution d : distributions) {
            if (d.getId().equalsIgnoreCase(id)) {
                return d;
            }
        }
        throw new DataNotFoundException("Distribusi dengan ID '" + id + "' tidak ditemukan");
    }

    public int getTotalDonatedPortions() {
        return stock.stream().mapToInt(FoodItem::getTotalPortions).sum();
    }

    public int getTotalDeliveredPortions() {
        return distributions.stream()
                .filter(d -> d.getStatus() == Status.DELIVERED)
                .mapToInt(Distribution::getPortions)
                .sum();
    }

    public int getTotalPlannedPortions() {
        return distributions.stream()
                .filter(d -> d.getStatus() == Status.PLANNED)
                .mapToInt(Distribution::getPortions)
                .sum();
    }

    public String report() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        StringBuilder sb = new StringBuilder();
        sb.append("=== LAPORAN PENYELAMATAN PANGAN (").append(now.format(fmt)).append(") ===\n");
        sb.append(String.format("Total Donasi Masuk       : %d porsi\n", getTotalDonatedPortions()));
        sb.append(String.format("Berhasil Terdistribusi   : %d porsi\n", getTotalDeliveredPortions()));
        sb.append(String.format("Dalam Rencana (PLANNED)  : %d porsi\n", getTotalPlannedPortions()));
        sb.append(String.format("Terbuang (Kedaluwarsa)   : %d porsi\n", wastedPortions));
        sb.append("Pemenuhan Kebutuhan Harian Penerima:\n");
        for (Recipient r : recipients.values()) {
            double pct = (r.getDailyNeed() > 0) ? (100.0 * r.getReceived() / r.getDailyNeed()) : 0.0;
            sb.append(String.format("- %-26s (%-12s | %.1f km): %d/%d porsi (%.0f%%)\n",
                    r.getName(), r.getType(), r.getDistanceKm(), r.getReceived(), r.getDailyNeed(), pct));
        }
        return sb.toString();
    }

    public Collection<Donor> getDonors() {
        return Collections.unmodifiableCollection(donors.values());
    }

    public Collection<Recipient> getRecipients() {
        return Collections.unmodifiableCollection(recipients.values());
    }

    public List<FoodItem> getStock() {
        return Collections.unmodifiableList(stock);
    }

    public List<Distribution> getDistributions() {
        return Collections.unmodifiableList(distributions);
    }

    public LocalDateTime getNow() {
        return now;
    }

    public int getWastedPortions() {
        return wastedPortions;
    }
}
