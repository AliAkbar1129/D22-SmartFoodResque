package app.main;

import app.config.DataStore;
import app.controller.*;
import app.model.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

public class TestRunner {
    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        System.out.println("=== MENJALANKAN 15 SKENARIO PENGUJIAN (T01 - T15) ===");

        runTest("T01: Donasi makanan matang valid", () -> {
            FoodRescueService s = baseService();
            Donation dn = s.startDonation("D01");
            s.addFood(dn.getId(), "COOKED", "Nasi Liwet", 30, s.getNow().plusHours(5));
            assertEquals(1, s.getStock().size());
            assertEquals(30, s.getTotalDonatedPortions());
        });

        runTest("T02: Makanan matang di bawah batas aman (< 2 jam)", () -> {
            FoodRescueService s = baseService();
            Donation dn = s.startDonation("D01");
            assertThrows(FoodExpiredException.class, () ->
                s.addFood(dn.getId(), "COOKED", "Sup Ayam", 10, s.getNow().plusHours(1))
            );
        });

        runTest("T03: Batas aman berbeda per kategori (Polimorfisme)", () -> {
            FoodRescueService s = baseService();
            Donation dn = s.startDonation("D03");
            assertThrows(FoodExpiredException.class, () ->
                s.addFood(dn.getId(), "FRESH", "Bayam Segar", 10, s.getNow().plusHours(10))
            );
            s.addFood(dn.getId(), "PACKAGED", "Biskuit Kaleng", 15, s.getNow().plusHours(30));
            assertEquals(1, s.getStock().size());
        });

        runTest("T04: Donor tidak ditemukan", () -> {
            FoodRescueService s = baseService();
            assertThrows(DataNotFoundException.class, () -> s.startDonation("XXX"));
        });

        runTest("T05: Kategori makanan tidak dikenal", () -> {
            FoodRescueService s = baseService();
            Donation dn = s.startDonation("D01");
            assertThrows(IllegalArgumentException.class, () ->
                s.addFood(dn.getId(), "ALIEN", "Makanan Asing", 5, s.getNow().plusHours(10))
            );
        });

        runTest("T06: Strategi prioritas penerima", () -> {
            FoodRescueService s = new FoodRescueService();
            s.registerDonor(new Restaurant("D01", "Resto", "Tasik"));
            s.registerRecipient(new CommunityKitchen("R02", "Dapur Umum", "Tasik", 1.0, 20));
            s.registerRecipient(new Orphanage("R01", "Panti Asuhan", "Tasik", 3.0, 20));
            Donation dn = s.startDonation("D01");
            s.addFood(dn.getId(), "COOKED", "Nasi Box", 20, s.getNow().plusHours(5));
            List<Distribution> res = s.planDistribution(new PriorityStrategy());
            assertEquals(1, res.size());
            assertEquals("R01", res.get(0).getRecipient().getId());
            assertEquals(20, res.get(0).getPortions());
        });

        runTest("T07: Batas alokasi tidak melebihi stok & kebutuhan", () -> {
            FoodRescueService s = new FoodRescueService();
            s.registerDonor(new Restaurant("D01", "Resto", "Tasik"));
            s.registerRecipient(new Orphanage("R01", "Panti 1", "Tasik", 2.0, 20));
            s.registerRecipient(new ElderlyHome("R02", "Panti 2", "Tasik", 2.5, 20));
            Donation dn = s.startDonation("D01");
            s.addFood(dn.getId(), "COOKED", "Paket Nasi", 40, s.getNow().plusHours(5));
            List<Distribution> res = s.planDistribution(new PriorityStrategy());
            int total = res.stream().mapToInt(Distribution::getPortions).sum();
            assertEquals(40, total);
        });

        runTest("T08: Pembatalan distribusi mengembalikan stok", () -> {
            FoodRescueService s = baseService();
            Donation dn = s.startDonation("D01");
            FoodItem food = s.addFood(dn.getId(), "COOKED", "Nasi", 20, s.getNow().plusHours(5));
            List<Distribution> res = s.planDistribution(new PriorityStrategy());
            s.cancelDistribution(res.get(0).getId());
            assertEquals(20, food.getAvailablePortions());
            assertEquals(Status.CANCELLED, res.get(0).getStatus());
        });

        runTest("T09: Konfirmasi pengiriman valid", () -> {
            FoodRescueService s = baseService();
            Donation dn = s.startDonation("D01");
            s.addFood(dn.getId(), "COOKED", "Nasi", 20, s.getNow().plusHours(5));
            List<Distribution> res = s.planDistribution(new PriorityStrategy());
            s.confirmDelivery(res.get(0).getId());
            assertEquals(Status.DELIVERED, res.get(0).getStatus());
            assertEquals(20, s.getTotalDeliveredPortions());
        });

        runTest("T10: Konfirmasi ganda transaksi final ditolak", () -> {
            FoodRescueService s = baseService();
            Donation dn = s.startDonation("D01");
            s.addFood(dn.getId(), "COOKED", "Nasi", 20, s.getNow().plusHours(5));
            List<Distribution> res = s.planDistribution(new PriorityStrategy());
            String distId = res.get(0).getId();
            s.confirmDelivery(distId);
            assertThrows(IllegalStateException.class, () -> s.confirmDelivery(distId));
        });

        runTest("T11: Stok kedaluwarsa dicatat sebagai terbuang", () -> {
            FoodRescueService s = baseService();
            Donation dn = s.startDonation("D01");
            s.addFood(dn.getId(), "COOKED", "Nasi", 25, s.getNow().plusHours(5));
            s.advanceHours(6);
            assertEquals(25, s.getWastedPortions());
        });

        runTest("T12: Makanan di bawah batas aman tidak dialokasikan", () -> {
            FoodRescueService s = baseService();
            Donation dn = s.startDonation("D01");
            s.addFood(dn.getId(), "COOKED", "Nasi", 15, s.getNow().plusHours(3));
            s.advanceHours(2); // sisa 1 jam (< 2 jam)
            List<Distribution> res = s.planDistribution(new PriorityStrategy());
            assertEquals(0, res.size());
        });

        runTest("T13: Strategi jarak terdekat", () -> {
            FoodRescueService s = new FoodRescueService();
            s.registerDonor(new Restaurant("D01", "Resto", "Tasik"));
            s.registerRecipient(new Orphanage("R01", "Panti Asuhan", "Tasik", 3.0, 20));
            s.registerRecipient(new CommunityKitchen("R02", "Dapur Umum", "Tasik", 1.0, 20));
            Donation dn = s.startDonation("D01");
            s.addFood(dn.getId(), "COOKED", "Nasi", 20, s.getNow().plusHours(5));
            List<Distribution> res = s.planDistribution(new NearestStrategy());
            assertEquals("R02", res.get(0).getRecipient().getId());
        });

        runTest("T14: ID donor duplikat ditolak", () -> {
            FoodRescueService s = baseService();
            assertThrows(IllegalArgumentException.class, () ->
                s.registerDonor(new Restaurant("D01", "Duplikat", "Tasik"))
            );
        });

        runTest("T15: Persistensi data simpan & muat", () -> {
            Path temp = Files.createTempFile("foodrescue_test", ".dat");
            DataStore ds = new DataStore(temp);
            FoodRescueService s1 = baseService();
            Donation dn = s1.startDonation("D01");
            s1.addFood(dn.getId(), "COOKED", "Nasi", 30, s1.getNow().plusHours(5));
            ds.save(s1);
            FoodRescueService s2 = ds.load();
            assertEquals(s1.getTotalDonatedPortions(), s2.getTotalDonatedPortions());
            Files.deleteIfExists(temp);
        });

        System.out.println("Ringkasan Hasil: " + passed + " lulus, " + failed + " gagal.");
    }

    private static FoodRescueService baseService() {
        FoodRescueService s = new FoodRescueService(LocalDateTime.of(2026, 12, 2, 20, 0));
        s.registerDonor(new Restaurant("D01", "Warung Sunda Sari", "Tasikmalaya"));
        s.registerDonor(new Supermarket("D03", "Superindo Tasik", "Tasikmalaya"));
        s.registerRecipient(new Orphanage("R01", "Panti Asuhan Al-Hikmah", "Tasikmalaya", 2.5, 40));
        return s;
    }

    @FunctionalInterface
    interface TestCase {
        void run() throws Exception;
    }

    private static void runTest(String name, TestCase tc) {
        try {
            tc.run();
            passed++;
            System.out.println("[LULUS] " + name);
        } catch (Throwable t) {
            failed++;
            System.out.println("[GAGAL] " + name + " -> " + t);
        }
    }

    private static void assertEquals(Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }

    private static void assertThrows(Class<? extends Throwable> expectedType, TestCase action) {
        try {
            action.run();
        } catch (Throwable t) {
            if (expectedType.isInstance(t)) {
                return;
            }
            throw new AssertionError("Expected " + expectedType.getSimpleName() + " but got " + t.getClass().getSimpleName());
        }
        throw new AssertionError("Expected exception " + expectedType.getSimpleName() + " was not thrown");
    }
}
