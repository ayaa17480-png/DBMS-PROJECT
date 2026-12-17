package com.mycompany.dbms.project;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.time.LocalDate;
import java.util.List;

public class TestMain {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dbms");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            CharityKitchen kitchen = em.find(CharityKitchen.class, 1);

            Meal rice = new Meal("Rice with vegetables", "Lunch", 50, 50,
                    LocalDate.now().plusDays(3), kitchen);
            Meal soup = new Meal("Lentil soup", "Lunch", 30, 30,
                    LocalDate.now().plusDays(2), kitchen);
            em.persist(rice);
            em.persist(soup);

            // every request belongs to a beneficiary (run BeneficiaryApp first)
            Beneficiary beneficiary = em.createQuery(
                    "SELECT b FROM Beneficiary b ORDER BY b.id", Beneficiary.class)
                    .getResultList().get(0);
            MealRequest request = new MealRequest(beneficiary, LocalDate.now(), "PENDING");
            request.addMeal(rice, 3);
            request.addMeal(soup, 2);
            em.persist(request);

            em.getTransaction().commit();
            System.out.println("Saved request id = " + request.getRequestId());

            List<MealRequestInclude> rows = em
                    .createQuery("SELECT i FROM MealRequestInclude i", MealRequestInclude.class)
                    .getResultList();
            for (MealRequestInclude i : rows) {
                System.out.println("request " + i.getMealRequest().getRequestId()
                        + " -> " + i.getMeal().getMealName()
                        + " x" + i.getQuantity());
            }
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