package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class FoodSeeder {

    public static void seed(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();
        try {
            Long count = em.createQuery("SELECT COUNT(f) FROM FoodItem f", Long.class)
        .getSingleResult();
if (count > 0) {
    System.out.println("Food data already exists");
    return;
}
            em.getTransaction().begin();

            addItem(em, "Rice", "Grains", "kg", "50",
                    LocalDate.of(2027, 6, 1), "Keep dry");
            addItem(em, "Milk", "Dairy", "liter", "20",
                    LocalDate.of(2027, 1, 15), "Keep refrigerated");

            em.getTransaction().commit();
            System.out.println("Food data inserted");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    private static void addItem(EntityManager em, String name, String category,
            String unit, String quantity, LocalDate expiry, String condition) {
        FoodItem item = new FoodItem();
        item.setItemName(name);
        item.setCategory(category);
        item.setUnit(unit);
        item.setQuantityInStock(new BigDecimal(quantity));
        item.setExpiryDate(expiry);
        em.persist(item);

        FoodItemStorageCondition c = new FoodItemStorageCondition();
        c.setFoodItem(item);
        c.setStorageCondition(condition);
        em.persist(c);
    }
}