package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.time.LocalDate;

public class BeneficiaryApp {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dbms");
        seed(emf);
        emf.close();
    }

    static void seed(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            Long count = em.createQuery("SELECT COUNT(b) FROM Beneficiary b", Long.class)
                    .getSingleResult();
            if (count > 0) {
                System.out.println("Beneficiary data already exists");
                return;
            }
            em.getTransaction().begin();

            Beneficiary b1 = new Beneficiary("Individual", "Mona", "Hassan",
                    LocalDate.of(1985, 3, 12), "Cairo", "Nasr City", "Abbas El-Akkad St");
            b1.addPhone("01012345678");
            b1.addPhone("01234567890");
            b1.addMedicalCondition("Diabetes", "Moderate", "Needs low-sugar meals");

            Beneficiary b2 = new Beneficiary("Family", "Ahmed", "Ibrahim",
                    LocalDate.of(1978, 7, 25), "Giza", "Dokki", "Tahrir St");
            b2.addPhone("01155551234");
            b2.addMedicalCondition("Hypertension", "Mild", "Low-salt diet");
            b2.addMedicalCondition("Gluten Allergy", "Severe", "No wheat products");

            em.persist(b1);
            em.persist(b2);

            em.persist(new MealRequest(b1, LocalDate.now(), "Pending"));
            em.persist(new MealRequest(b2, LocalDate.now(), "Approved"));

            em.getTransaction().commit();
            System.out.println("Seeding done");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}