package com.event.negotiator.config;

import com.event.negotiator.model.*;
import com.event.negotiator.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private EventReqsRepository eventReqsRepository;

    @Autowired
    private FinalQuoteRepository finalQuoteRepository;

    @Override
    public void run(String... args) throws Exception {
        // 1. Seed Users
        if (userRepository.count() == 0) {
            User defaultUser = new User(
                    "Alex Mercer",
                    "alex.mercer@example.com",
                    "+1 (555) 019-2834",
                    "742 Evergreen Terrace, Springfield",
                    "https://images.unsplash.com/photo-1535713875002-d1d0cf377fde?auto=format&fit=crop&q=80&w=200",
                    false,
                    "password"
            );
            userRepository.save(defaultUser);

            User adminUser = new User(
                    "Admin Supervisor",
                    "admin@negotiator.com",
                    "+1 (555) 999-0000",
                    "HQ Administrative Block, Sector 4",
                    "https://images.unsplash.com/photo-1570295999919-56ceb5ecca61?auto=format&fit=crop&q=80&w=200",
                    true,
                    "password"
            );
            userRepository.save(adminUser);
        }

        // 2. Seed Suppliers
        if (supplierRepository.count() == 0) {
            // Supplier 1
            Supplier s1 = new Supplier();
            s1.setId("1");
            s1.setName("Crystal Palace Ballroom");
            s1.setCategory("Venue");
            s1.setRating(4.8);
            s1.setPrice(250000);
            s1.setLocation("Downtown City Center");
            s1.setImage("https://images.unsplash.com/photo-1519167758481-83f550bb49b3?auto=format&fit=crop&q=80&w=800");
            s1.setDescription("A luxurious banqueting ballroom featuring modern crystal chandeliers, high ceilings, and a spacious stage. Ideal for premium wedding receptions and major corporate galas.");
            s1.setFacilities(Arrays.asList("A/C Ballroom", "Stage Lighting", "Valet Parking", "Dedicated Bride Suite", "In-house Audio System"));
            s1.setGallery(Arrays.asList(
                    "https://images.unsplash.com/photo-1519167758481-83f550bb49b3?auto=format&fit=crop&q=80&w=800",
                    "https://images.unsplash.com/photo-1464366400600-7168b8af9bc3?auto=format&fit=crop&q=80&w=800",
                    "https://images.unsplash.com/photo-1507504038482-7621c51b3050?auto=format&fit=crop&q=80&w=800"
            ));
            List<Review> r1 = new ArrayList<>();
            r1.add(new Review("Jane Miller", 5, "Stunning place! The service was flawless.", "2026-05-14"));
            r1.add(new Review("Robert Dow", 4, "Spacious and elegant, slightly expensive but worth it.", "2026-06-01"));
            s1.setReviews(r1);
            supplierRepository.save(s1);

            // Supplier 2
            Supplier s2 = new Supplier();
            s2.setId("2");
            s2.setName("Gourmet Feast Caterers");
            s2.setCategory("Catering");
            s2.setRating(4.7);
            s2.setPrice(75000);
            s2.setLocation("North Suburbs");
            s2.setImage("https://images.unsplash.com/photo-1555244162-803834f70033?auto=format&fit=crop&q=80&w=800");
            s2.setDescription("Premium catering service delivering traditional, international, and fusion cuisines. We curate customized menus using fresh local ingredients for crowds of any size.");
            s2.setFacilities(Arrays.asList("Custom Menu Curation", "Live Cooking Stations", "Buffet Cleanup", "Wait Staffing", "Desert Display Counter"));
            s2.setGallery(Arrays.asList(
                    "https://images.unsplash.com/photo-1555244162-803834f70033?auto=format&fit=crop&q=80&w=800",
                    "https://images.unsplash.com/photo-1504674900247-0877df9cc836?auto=format&fit=crop&q=80&w=800"
            ));
            List<Review> r2 = new ArrayList<>();
            r2.add(new Review("David Beckham", 5, "The sushi counter and desserts were the highlight of the night!", "2026-04-20"));
            s2.setReviews(r2);
            supplierRepository.save(s2);

            // Supplier 3
            Supplier s3 = new Supplier();
            s3.setId("3");
            s3.setName("Vivid Memories Photography");
            s3.setCategory("Photography");
            s3.setRating(4.9);
            s3.setPrice(60000);
            s3.setLocation("West Metro");
            s3.setImage("https://images.unsplash.com/photo-1516035069371-29a1b244cc32?auto=format&fit=crop&q=80&w=800");
            s3.setDescription("Award-winning photo and video production company specializing in candid event journalism, cinematic highlights reels, and aerial drone captures.");
            s3.setFacilities(Arrays.asList("Candid Photography", "Cinematic Drone Shots", "High-Res Digital Album", "Pre-event Shoot", "Fast 2-Week Delivery"));
            s3.setGallery(Arrays.asList(
                    "https://images.unsplash.com/photo-1516035069371-29a1b244cc32?auto=format&fit=crop&q=80&w=800",
                    "https://images.unsplash.com/photo-1520854221256-17451cc35953?auto=format&fit=crop&q=80&w=800"
            ));
            List<Review> r3 = new ArrayList<>();
            r3.add(new Review("Sara Green", 5, "Unbelievable photos. They captured every emotional moment.", "2026-06-25"));
            s3.setReviews(r3);
            supplierRepository.save(s3);

            // Supplier 4
            Supplier s4 = new Supplier();
            s4.setId("4");
            s4.setName("Floral Fantasy Decors");
            s4.setCategory("Decoration");
            s4.setRating(4.5);
            s4.setPrice(110000);
            s4.setLocation("South City Side");
            s4.setImage("https://images.unsplash.com/photo-1523438885200-e635ba2c371e?auto=format&fit=crop&q=80&w=800");
            s4.setDescription("Creative design studio designing custom event environments, floral installations, archways, mood lighting panels, and themed wedding stages.");
            s4.setFacilities(Arrays.asList("Fresh Floral Mandaps", "LED Mood Wash Lights", "Theme Stage Backdrops", "Entrance Entrance Archway", "Table Centerpieces"));
            s4.setGallery(Arrays.asList(
                    "https://images.unsplash.com/photo-1523438885200-e635ba2c371e?auto=format&fit=crop&q=80&w=800",
                    "https://images.unsplash.com/photo-1527529482837-4698179dc6ce?auto=format&fit=crop&q=80&w=800"
            ));
            List<Review> r4 = new ArrayList<>();
            r4.add(new Review("Nate Cole", 4, "Beautiful flowers, setup was done perfectly on time.", "2026-03-10"));
            s4.setReviews(r4);
            supplierRepository.save(s4);

            // Supplier 5
            Supplier s5 = new Supplier();
            s5.setId("5");
            s5.setName("Beat Drop Sound & DJ");
            s5.setCategory("DJ");
            s5.setRating(4.6);
            s5.setPrice(45000);
            s5.setLocation("East Coast Line");
            s5.setImage("https://images.unsplash.com/photo-1470225620780-dba8ba36b745?auto=format&fit=crop&q=80&w=800");
            s5.setDescription("Professional DJ and high-end sound system rentals. We offer customizable playlists, premium subwoofer stacks, smoke machines, and dynamic dance floor laser lights.");
            s5.setFacilities(Arrays.asList("Dual Subwoofer Console", "Pioneer Controller Deck", "Dance Floor Moving Beams", "Haze/Fog Emitters", "Wireless MIC sets"));
            s5.setGallery(Arrays.asList(
                    "https://images.unsplash.com/photo-1470225620780-dba8ba36b745?auto=format&fit=crop&q=80&w=800",
                    "https://images.unsplash.com/photo-1516450360452-9312f5e86fc7?auto=format&fit=crop&q=80&w=800"
            ));
            List<Review> r5 = new ArrayList<>();
            r5.add(new Review("Marcus V.", 5, "Had the crowd dancing until 2 AM! Excellent track selections.", "2026-07-02"));
            s5.setReviews(r5);
            supplierRepository.save(s5);
        }

        // 3. Seed Events
        if (eventReqsRepository.count() == 0) {
            EventReqs e1 = new EventReqs(
                    "e1",
                    "Grand Royal Wedding",
                    "Wedding",
                    "Downtown City Center",
                    "2026-12-18",
                    350,
                    500000,
                    "Requires premium catering, floral decoration, sound system, photography, and a large indoor stage.",
                    "AI Requirements Vector: CATEGORY: [Venue, Decoration, Photography, Catering, DJ] | HEADCOUNT: 350 | BUDGET: 500,000 | STYLE: Premium/Traditional. Critical keywords extracted: premium, floral, stage, sound."
            );
            eventReqsRepository.save(e1);
        }

        // 4. Seed Quotes
        if (finalQuoteRepository.count() == 0) {
            FinalQuote q1 = new FinalQuote(
                    "q1",
                    "1",
                    "Crystal Palace Ballroom",
                    "Venue",
                    250000,
                    212500,
                    37500,
                    38250,
                    250750,
                    "pending",
                    "2026-07-16"
            );
            finalQuoteRepository.save(q1);
        }
    }
}
