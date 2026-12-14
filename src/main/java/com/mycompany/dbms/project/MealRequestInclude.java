package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "include")
public class MealRequestInclude {

    @EmbeddedId
    private MealRequestIncludeId id = new MealRequestIncludeId();

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("requestId")
    @JoinColumn(name = "request_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private MealRequest mealRequest;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("mealId")
    @JoinColumn(name = "meal_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Meal meal;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    public MealRequestInclude() {}

    public MealRequestInclude(MealRequest mealRequest, Meal meal, Integer quantity) {
        this.mealRequest = mealRequest;
        this.meal = meal;
        this.quantity = quantity;
    }

    public MealRequestIncludeId getId() { return id; }
    public void setId(MealRequestIncludeId id) { this.id = id; }

    public MealRequest getMealRequest() { return mealRequest; }
    public void setMealRequest(MealRequest mealRequest) { this.mealRequest = mealRequest; }

    public Meal getMeal() { return meal; }
    public void setMeal(Meal meal) { this.meal = meal; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    @Embeddable
    public static class MealRequestIncludeId implements Serializable {

        @Column(name = "request_id")
        private Integer requestId;

        @Column(name = "meal_id")
        private Integer mealId;

        public MealRequestIncludeId() {}

        public MealRequestIncludeId(Integer requestId, Integer mealId) {
            this.requestId = requestId;
            this.mealId = mealId;
        }

        public Integer getRequestId() { return requestId; }
        public void setRequestId(Integer requestId) { this.requestId = requestId; }

        public Integer getMealId() { return mealId; }
        public void setMealId(Integer mealId) { this.mealId = mealId; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof MealRequestIncludeId)) return false;
            MealRequestIncludeId that = (MealRequestIncludeId) o;
            return Objects.equals(requestId, that.requestId) && Objects.equals(mealId, that.mealId);
        }

        @Override
        public int hashCode() { return Objects.hash(requestId, mealId); }
    }
}