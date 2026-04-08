package org.bhupendra.year26.fromAI.adssystem;

import org.bhupendra.year26.fromAI.adssystem.enums.AdType;
import org.bhupendra.year26.fromAI.adssystem.enums.SlotType;
import org.bhupendra.year26.fromAI.adssystem.model.Ad;
import org.bhupendra.year26.fromAI.adssystem.model.AdSlot;
import org.bhupendra.year26.fromAI.adssystem.model.Advertiser;
import org.bhupendra.year26.fromAI.adssystem.model.Campaign;
import org.bhupendra.year26.fromAI.adssystem.repository.*;
import org.bhupendra.year26.fromAI.adssystem.service.*;
import org.bhupendra.year26.fromAI.adssystem.strategy.AdSelectionStrategy;
import org.bhupendra.year26.fromAI.adssystem.strategy.HighestBidAdStrategy;
import org.bhupendra.year26.fromAI.adssystem.strategy.RandomAdStrategy;

import java.util.function.Function;

public class Simulation {

    public static void main(String[] args) {
        // --- Repositories ---
        AdvertiserRepo advertiserRepo = new AdvertiserRepo();

        CampaignRepo campaignRepo = new CampaignRepo();

        AdRepo adRepo = new AdRepo();
        AdSlotRepo adSlotRepo = new AdSlotRepo();
        ImpressionRepo impressionRepo = new ImpressionRepo();

        // --- Services ---
        AdvertiserService advertiserService = new AdvertiserService(advertiserRepo);
        CampaignService campaignService = new CampaignService(campaignRepo, advertiserRepo);

        AdService adService = new AdService(adRepo, campaignRepo);

        // ========== 1. Register Advertisers ==========
        System.out.println("*** Register Advertisers ***\n");
        Advertiser adv1 = advertiserService.register("adv-1", "TechCorp");
        System.out.println("Registered: " + adv1.getName() + " (id: " + adv1.getId() + ")");
        Advertiser adv2 = advertiserService.register("adv-2", "FashionHub");
        System.out.println("Registered: " + adv2.getName() + " (id: " + adv2.getId() + ")");
        Advertiser adv3 = advertiserService.register("adv-3", "TravelNow");
        System.out.println("Registered: " + adv3.getName() + " (id: " + adv3.getId() + ")\n");

        // ========== 2. Create Campaigns ==========
        System.out.println("*** Create Campaigns ***\n");
        Campaign camp1 = campaignService.createCampaign("camp-1", adv1.getId(), "Summer Sale", 100.0, 5.0);
        System.out.println("Campaign: " + camp1.getName() + " | budget: $" + camp1.getBudget() + " | CPM: $" + camp1.getBidPerImpression());
        Campaign camp2 = campaignService.createCampaign("camp-2", adv2.getId(), "New Collection", 50.0, 8.0);
        System.out.println("Campaign: " + camp2.getName() + " | budget: $" + camp2.getBudget() + " | CPM: $" + camp2.getBidPerImpression());
        Campaign camp3 = campaignService.createCampaign("camp-3", adv3.getId(), "Weekend Getaway", 30.0, 4.0);
        System.out.println("Campaign: " + camp3.getName() + " | budget: $" + camp3.getBudget() + " | CPM: $" + camp3.getBidPerImpression() + "\n");

        // ========== 3. Create Ads under Campaigns ==========
        System.out.println("*** Create Ads ***\n");
        Ad ad1 = adService.createAd("ad-1", camp1.getId(), "Buy laptops 20% off!", AdType.BANNER);
        Ad ad2 = adService.createAd("ad-2", camp1.getId(), "https://cdn.example/banner.png", AdType.BANNER);
        Ad ad3 = adService.createAd("ad-3", camp2.getId(), "New summer collection", AdType.NATIVE);
        Ad ad4 = adService.createAd("ad-4", camp3.getId(), "Book flights now", AdType.BANNER);
        System.out.println("Ad-1 (camp-1): " + ad1.getCreativeContent());
        System.out.println("Ad-2 (camp-1): " + ad2.getCreativeContent());
        System.out.println("Ad-3 (camp-2): " + ad3.getCreativeContent());
        System.out.println("Ad-4 (camp-3): " + ad4.getCreativeContent() + "\n");

        // ========== 4. Register Ad Slots (Publisher) ==========
        System.out.println("*** Register Ad Slots ***\n");
        AdSlot sidebarSlot = new AdSlot("slot-sidebar", "home", SlotType.SIDEBAR, 300, 250);
        adSlotRepo.save(sidebarSlot);
        AdSlot headerSlot = new AdSlot("slot-header", "home", SlotType.HEADER, 728, 90);
        adSlotRepo.save(headerSlot);
        System.out.println("Slot: slot-sidebar (SIDEBAR 300x250) on page home");
        System.out.println("Slot: slot-header (HEADER 728x90) on page home\n");

        // ========== 5. Ad Serving — Highest Bid Strategy ==========
        System.out.println("*** Ad Serving (Highest Bid Strategy) ***\n");
        Function<Ad, Double> bidProvider = ad -> campaignRepo.getById(ad.getCampaignId()).getBidPerImpression();
        AdSelectionStrategy highestBidStrategy = new HighestBidAdStrategy(bidProvider);
        AdServingService adServingService = new AdServingService(adRepo, campaignRepo, adSlotRepo, impressionRepo, highestBidStrategy);

        for (int i = 0; i < 6; i++) {
            Ad served = adServingService.serveAd("slot-sidebar", "user-" + i);
            if (served != null) {
                String campaignName = campaignRepo.getById(served.getCampaignId()).getName();
                System.out.println("Request " + (i + 1) + " → Served: \"" + served.getCreativeContent() + "\" (campaign: " + campaignName + ")");
            } else {
                System.out.println("Request " + (i + 1) + " → No fill");
            }
        }

        // ========== 6. Campaign Spend & Impression Report ==========
        System.out.println("\n*** Campaign Spend & Impression Report ***\n");
        System.out.println("Campaign: " + camp1.getName() + " | spent: $" + camp1.getSpent() + " / $" + camp1.getBudget());
        System.out.println("Campaign: " + camp2.getName() + " | spent: $" + camp2.getSpent() + " / $" + camp2.getBudget());
        System.out.println("Campaign: " + camp3.getName() + " | spent: $" + camp3.getSpent() + " / $" + camp3.getBudget());
        System.out.println("\nImpressions per ad:");
        System.out.println("  ad-1: " + adServingService.getImpressionCount("ad-1"));
        System.out.println("  ad-2: " + adServingService.getImpressionCount("ad-2"));
        System.out.println("  ad-3: " + adServingService.getImpressionCount("ad-3"));
        System.out.println("  ad-4: " + adServingService.getImpressionCount("ad-4") + "\n");

        // ========== 7. Pause Campaign — then serve again ==========
        System.out.println("*** Pause Campaign (camp-2) and Serve Again ***\n");
        campaignService.pauseCampaign(camp2.getId());
        Ad afterPause = adServingService.serveAd("slot-sidebar", "user-99");
        if (afterPause != null) {
            System.out.println("Served after pause: \"" + afterPause.getCreativeContent() + "\" (campaign: " + campaignRepo.getById(afterPause.getCampaignId()).getName() + ")");
        } else {
            System.out.println("No fill (only paused/out-of-budget campaigns left for this slot)\n");
        }

        // ========== 8. Optional: Random Strategy ==========
        System.out.println("*** Ad Serving with Random Strategy (header slot) ***\n");
        AdSelectionStrategy randomStrategy = new RandomAdStrategy();
        AdServingService randomServingService = new AdServingService(adRepo, campaignRepo, adSlotRepo, impressionRepo, randomStrategy);
        for (int i = 0; i < 3; i++) {
            Ad served = randomServingService.serveAd("slot-header", "user-r" + i);
            if (served != null) {
                System.out.println("Header request " + (i + 1) + " → \"" + served.getCreativeContent() + "\"");
            }
        }
        System.out.println("\n--- Simulation complete ---");
    }
}
