package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "food_item_storage_condition")
@IdClass(FoodItemStorageCondition.Key.class)
public class FoodItemStorageCondition {

    @Id
    @ManyToOne
    @JoinColumn(name = "item_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private FoodItem foodItem;

    @Id
    @Column(name = "storage_condition", length = 100)
    private String storageCondition;

    
    public static class Key implements Serializable {
        private Integer foodItem;
        private String storageCondition;

        @Override
        public boolean equals(Object o) {
            if (!(o instanceof Key)) return false;
            Key k = (Key) o;
            return Objects.equals(foodItem, k.foodItem)
                    && Objects.equals(storageCondition, k.storageCondition);
        }

        @Override
        public int hashCode() {
            return Objects.hash(foodItem, storageCondition);
        }
    }

    public FoodItem getFoodItem() {
        return foodItem;
    }

    public void setFoodItem(FoodItem foodItem) {
        this.foodItem = foodItem;
    }

    public String getStorageCondition() {
        return storageCondition;
    }

    public void setStorageCondition(String storageCondition) {
        this.storageCondition = storageCondition;
    }

}