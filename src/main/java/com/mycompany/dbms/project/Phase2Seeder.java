package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

// Seeds distribution, delivery, volunteer_phone and volunteer location
public class Phase2Seeder {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dbms");
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            List<MealRequest> requests = em.createQuery(
                    "SELECT r FROM MealRequest r ORDER BY r.requestId", MealRequest.class)
                    .getResultList();
            List<CharityKitchen> kitchens = em.createQuery(
                    "SELECT k FROM CharityKitchen k ORDER BY k.kitchenId", CharityKitchen.class)
                    .getResultList();
            List<Volunteer> volunteers = em.createQuery(
                    "SELECT v FROM Volunteer v ORDER BY v.volunteerId", Volunteer.class)
                    .getResultList();

            if (requests.size() < 2 || kitchens.size() < 2 || volunteers.size() < 2) {
                throw new IllegalStateException("Run KitchenSeeder and BeneficiaryApp first");
            }

            if (count(em, "Distribution") == 0) {
                Distribution first = new Distribution(requests.get(0), kitchens.get(0),
                        LocalDate.now(), "Completed");
                Distribution second = new Distribution(requests.get(1), kitchens.get(1),
                        LocalDate.now(), "Scheduled");
                em.persist(first);
                em.persist(second);

                Delivery d1 = new Delivery("Nasr City", "Abbas El Akkad St", "Cairo",
                        LocalDate.now(), "Delivered", 3);
                d1.setDistribution(first);
                Delivery d2 = new Delivery("Dokki", "Tahrir St", "Giza",
                        LocalDate.now().plusDays(1), "Pending", 2);
                d2.setDistribution(second);
                em.persist(d1);
                em.persist(d2);
            }

            if (count(em, "VolunteerPhone") == 0) {
                em.persist(new VolunteerPhone(volunteers.get(0), "01011111111"));
                em.persist(new VolunteerPhone(volunteers.get(1), "01122222222"));
            }

            for (int i = 0; i < volunteers.size(); i++) {
                if (volunteers.get(i).getLocation() == null) {
                    volunteers.get(i).setLocation(i % 2 == 0 ? "Cairo" : "Giza");
                }
            }

            em.getTransaction().commit();
            System.out.println("Distributions: " + count(em, "Distribution"));
            System.out.println("Deliveries: " + count(em, "Delivery"));
            System.out.println("Volunteer phones: " + count(em, "VolunteerPhone"));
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

    private static long count(EntityManager em, String entity) {
        return em.createQuery("SELECT COUNT(x) FROM " + entity + " x", Long.class)
                .getSingleResult();
    }
}
