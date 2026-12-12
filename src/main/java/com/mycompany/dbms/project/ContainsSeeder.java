package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class ContainsSeeder {

    public static void seed(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            Long count = em.createQuery("SELECT COUNT(d) FROM DonationItem d", Long.class)
                    .getSingleResult();
            if (count > 0) {
                return;   
            }
            em.getTransaction().begin();

            List<FoodItem> items = em.createQuery(
                    "SELECT f FROM FoodItem f ORDER BY f.itemId", FoodItem.class)
                    .getResultList();

            addDonation(em, "Ali", "Hassan", "ali@example.com", "01000000001",
                    "Nour Kitchen", items.get(0), "10");
            addDonation(em, "Mona", "Adel", "mona@example.com", "01000000002",
                    "Amal Kitchen", items.get(1), "5");

            em.getTransaction().commit();
            System.out.println("Donation items inserted");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    private static void addDonation(EntityManager em, String first, String last,
            String email, String phone, String kitchenName,
            FoodItem item, String quantity) {
        Donor donor = new Donor(first, last, "Individual", email, LocalDate.now());
        donor.getPhones().add(phone);
        em.persist(donor);

        CharityKitchen kitchen = new CharityKitchen(kitchenName, "Main Street", "Cairo", 100);
        em.persist(kitchen);

        Donation donation = new Donation(LocalDate.now(), "Received", null, donor, kitchen);
        em.persist(donation);

        em.persist(new DonationItem(donation, item, new BigDecimal(quantity)));
    }
}