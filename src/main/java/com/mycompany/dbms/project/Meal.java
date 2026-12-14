package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "meal")
public class Meal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "meal_id")
    private Integer mealId;

    @Column(name = "meal_name", nullable = false, length = 100)
    private String mealName;

    @Column(name = "meal_type", length = 50)
    private String mealType;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "available")
    private Integer available;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "kitchen_id")
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private CharityKitchen kitchen;

    @OneToMany(mappedBy = "meal", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MealRequestInclude> includes = new ArrayList<>();

    public Meal() {}

    public Meal(String mealName, String mealType, Integer quantity,
                Integer available, LocalDate expiryDate, CharityKitchen kitchen) {
        this.mealName = mealName;
        this.mealType = mealType;
        this.quantity = quantity;
        this.available = available;
        this.expiryDate = expiryDate;
        this.kitchen = kitchen;
    }

    public Integer getMealId() { return mealId; }
    public void setMealId(Integer mealId) { this.mealId = mealId; }

    public String getMealName() { return mealName; }
    public void setMealName(String mealName) { this.mealName = mealName; }

    public String getMealType() { return mealType; }
    public void setMealType(String mealType) { this.mealType = mealType; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Integer getAvailable() { return available; }
    public void setAvailable(Integer available) { this.available = available; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }

    public CharityKitchen getKitchen() { return kitchen; }
    public void setKitchen(CharityKitchen kitchen) { this.kitchen = kitchen; }

    public List<MealRequestInclude> getIncludes() { return includes; }
    public void setIncludes(List<MealRequestInclude> includes) { this.includes = includes; }
}