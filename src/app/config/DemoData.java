package app.config;

import app.controller.FoodRescueService;
import app.model.*;
import java.time.LocalDateTime;

public class DemoData {
    public static FoodRescueService createDefaultService() {
        FoodRescueService service = new FoodRescueService(LocalDateTime.of(2026, 12, 2, 20, 0));
        try {
            service.registerDonor(new Restaurant("D01", "Warung Sunda Sari", "Jl. Siliwangi No. 10, Tasikmalaya"));
            service.registerDonor(new Hotel("D02", "Hotel Santika Tasik", "Jl. Yudanegara No. 57, Tasikmalaya"));
            service.registerDonor(new Supermarket("D03", "Superindo Tasik", "Jl. HZ Mustofa No. 120, Tasikmalaya"));

            service.registerRecipient(new Orphanage("R01", "Panti Asuhan Al-Hikmah", "Cihideung", 2.5, 40));
            service.registerRecipient(new ElderlyHome("R02", "Panti Jompo Harapan", "Tawang", 3.2, 25));
            service.registerRecipient(new CommunityKitchen("R03", "Dapur Umum Warga", "Mugarsari", 1.2, 60));

            LocalDateTime now = service.getNow();

            Donation dn1 = service.startDonation("D02");
            service.addFood(dn1.getId(), "COOKED", "Buffet Ayam Panggang", 50, now.plusHours(4));

            Donation dn2 = service.startDonation("D01");
            service.addFood(dn2.getId(), "COOKED", "Nasi Liwet", 30, now.plusHours(5));

            Donation dn3 = service.startDonation("D03");
            service.addFood(dn3.getId(), "FRESH", "Sayur Segar", 20, now.plusHours(20));
            service.addFood(dn3.getId(), "PACKAGED", "Roti Kemasan", 40, now.plusHours(36));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return service;
    }
}
