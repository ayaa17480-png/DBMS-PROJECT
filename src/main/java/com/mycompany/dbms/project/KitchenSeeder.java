package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

public class KitchenSeeder {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dbms");
        try {
            // Team seeders: food items, then donors, kitchens and donations
            FoodSeeder.seed(emf);
            ContainsSeeder.seed(emf);
            seed(emf);
            seedWorksAt(emf);
        } finally {
            emf.close();
        }
    }

    public static void seed(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            List<CharityKitchen> kitchens = em.createQuery(
                    "SELECT k FROM CharityKitchen k ORDER BY k.kitchenId", CharityKitchen.class)
                    .getResultList();

            int number = 1;
            for (CharityKitchen k : kitchens) {
                if (k.getGovernorate() == null) {
                    k.setGovernorate(number % 2 == 1 ? "Cairo" : "Giza");
                }
                if (k.getOpeningDate() == null) {
                    k.setOpeningDate(LocalDate.of(2019 + number % 5, 3, 15));
                }
                if (k.getPhones().isEmpty()) {
                    k.getPhones().add(String.format("010%08d", number));
                    k.getPhones().add(String.format("02%08d", number));
                }
                number++;
            }
            em.getTransaction().commit();
            System.out.println("Kitchen data ready: " + kitchens.size() + " kitchens");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // Works_At: volunteers <-> kitchens
    public static void seedWorksAt(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            Long count = em.createQuery("SELECT COUNT(w) FROM VolunteerKitchen w", Long.class)
                    .getSingleResult();
            if (count > 0) {
                return;
            }
            em.getTransaction().begin();

            List<CharityKitchen> kitchens = em.createQuery(
                    "SELECT k FROM CharityKitchen k ORDER BY k.kitchenId", CharityKitchen.class)
                    .getResultList();

            Volunteer sara = new Volunteer("Sara", "Ahmed", "sara.volunteer@example.com",
                    LocalDate.of(2003, 4, 10), "Active");
            Volunteer omar = new Volunteer("Omar", "Khaled", "omar.volunteer@example.com",
                    LocalDate.of(2002, 9, 5), "Active");
            em.persist(sara);
            em.persist(omar);

            em.persist(new VolunteerKitchen(sara, kitchens.get(0), LocalDate.now(), 10, "Cook"));
            em.persist(new VolunteerKitchen(omar, kitchens.get(1), LocalDate.now(), 6, "Packing"));

            em.getTransaction().commit();
            System.out.println("Works_At data inserted");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
