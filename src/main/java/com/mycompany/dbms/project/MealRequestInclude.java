package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

class MealRequestIncludeId implements Serializable {
    private String meal;
    private String mealRequest;

    public MealRequestIncludeId() {
    }

    public MealRequestIncludeId(String meal, String mealRequest) {
        this.meal = meal;
        this.mealRequest = mealRequest;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MealRequestIncludeId that)) return false;
        return Objects.equals(meal, that.meal) &&
               Objects.equals(mealRequest, that.mealRequest);
    }

    @Override
    public int hashCode() {
        return Objects.hash(meal, mealRequest);
    }
}

@Entity
@Table(name = "meal_request_include")
@IdClass(MealRequestIncludeId.class)
public class MealRequestInclude {

    @Id
    @ManyToOne
    @JoinColumn(name = "meal_name", nullable = false)
    private Meal meal;

    @Id
    @ManyToOne
    @JoinColumn(name = "institution_name", nullable = false)
    private MealRequest mealRequest;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    public MealRequestInclude() {
    }

    public Meal getMeal() {
        return meal;
    }

    public void setMeal(Meal meal) {
        this.meal = meal;
    }

    public MealRequest getMealRequest() {
        return mealRequest;
    }

    public void setMealRequest(MealRequest mealRequest) {
        this.mealRequest = mealRequest;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}