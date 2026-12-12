package com.mycompany.food.donation;

import com.mycompany.food.donation.entity.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;
import java.time.LocalDate;

public class FoodDonation {

    public static void main(String[] args) {
        // 1. Read persistence.xml and connect to PostgreSQL (tables get created here)
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("donationPU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // 2. Donors (with phone numbers)
            Donor d1 = new Donor("Ahmed", "Hassan", "Individual", "ahmed@example.com", LocalDate.of(2026, 1, 10));
            d1.getPhones().add("01011112222");
            d1.getPhones().add("01233334444");

            Donor d2 = new Donor("Sara", "Ali", "Company", "sara@example.com", LocalDate.of(2026, 2, 5));
            d2.getPhones().add("01099998888");
            d2.getPhones().add("01255556666");

            em.persist(d1);
            em.persist(d2);

            // 3. Charity kitchens
            CharityKitchen k1 = new CharityKitchen("Hope Kitchen", "12 Tahrir St", "Giza", 500);
            CharityKitchen k2 = new CharityKitchen("Warm Meals", "5 Nile St", "Cairo", 300);
            em.persist(k1);
            em.persist(k2);

            // 4. Food items
            FoodItem f1 = new FoodItem("Rice", "Dry goods", "kg", LocalDate.of(2027, 6, 30));
            FoodItem f2 = new FoodItem("Canned Beans", "Canned", "box", LocalDate.of(2027, 3, 15));
            em.persist(f1);
            em.persist(f2);

            // 5. Donations
            Donation n1 = new Donation(LocalDate.of(2026, 10, 20), "Received", null, d1, k1);
            Donation n2 = new Donation(LocalDate.of(2026, 11, 2), "Pending", "Deliver in the morning", d2, k2);
            em.persist(n1);
            em.persist(n2);

            // 6. Items inside each donation
            em.persist(new DonationItem(n1, f1, new BigDecimal("25")));
            em.persist(new DonationItem(n1, f2, new BigDecimal("10")));
            em.persist(new DonationItem(n2, f2, new BigDecimal("40")));
            em.persist(new DonationItem(n2, f1, new BigDecimal("15")));

            em.getTransaction().commit();
            System.out.println("Data seeded successfully!");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}