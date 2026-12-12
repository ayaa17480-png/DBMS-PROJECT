package com.mycompany.dbms.project;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.time.LocalDate;

public class DBMSPROJECT {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dbms");
        
       FoodSeeder.seed(emf);  
       ContainsSeeder.seed(emf);
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            String mealName = "Chicken Bowl";
            Meal existingMeal = em.find(Meal.class, mealName);

            if (existingMeal == null) {
                Meal meal = new Meal();
                meal.setMealName(mealName);
                meal.setAvailable(10);
                meal.setType("Main");
                meal.setExDate(LocalDate.parse("2026-12-20"));

                em.persist(meal);
                em.getTransaction().commit();
                System.out.println("Saved meal: " + mealName);
            } else {
                em.getTransaction().rollback();
                System.out.println("Meal already exists, skipped: " + mealName);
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