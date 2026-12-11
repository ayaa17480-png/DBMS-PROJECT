package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "meal")
public class Meal {

    @Id
    @Column(name = "meal_name", length = 100, nullable = false)
    private String mealName;

    @Column(name = "type", length = 50)
    private String type;

    @Column(name = "available")
    private Integer available;

    @Column(name = "ex_date")
    private LocalDate exDate;

    @OneToMany(mappedBy = "meal", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MealRequestInclude> mealRequestIncludes = new ArrayList<>();

    public Meal() {
    }

    public String getMealName() {
        return mealName;
    }

    public void setMealName(String mealName) {
        this.mealName = mealName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getAvailable() {
        return available;
    }

    public void setAvailable(Integer available) {
        this.available = available;
    }

    public LocalDate getExDate() {
        return exDate;
    }

    public void setExDate(LocalDate exDate) {
        this.exDate = exDate;
    }

    public List<MealRequestInclude> getMealRequestIncludes() {
        return mealRequestIncludes;
    }

    public void setMealRequestIncludes(List<MealRequestInclude> mealRequestIncludes) {
        this.mealRequestIncludes = mealRequestIncludes;
    }
}