/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dbms.project;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import java.util.function.Consumer;


public class DataModification {
     private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("dbms");
     
      public static <EntityType> boolean updateRecord(Class<EntityType> entityClass,Object id,Consumer<EntityType> updates) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        
        try {
            transaction.begin();
            EntityType entity = em.find(entityClass, id);
            if (entity == null) {
                transaction.rollback();
                return false;
            }
            updates.accept(entity);
            transaction.commit();
            return true;
        } 
        
        catch (RuntimeException e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        } 
        
        finally {
            em.close();
        }
    }

      public static <EntityType> boolean deleteRecord(Class<EntityType> entityClass,Object id) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            EntityType entity = em.find(entityClass, id);
            if (entity == null) {
                transaction.rollback();
                return false;
            }
            em.remove(entity);
            transaction.commit();
            return true;
            } 
        
        catch (RuntimeException e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        } 
        
        finally {
            em.close();
        }
    }
    
    }


