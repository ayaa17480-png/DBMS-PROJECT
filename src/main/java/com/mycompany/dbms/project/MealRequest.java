package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "meal_request")
public class MealRequest {

    @Id
    @Column(name = "institution_name", length = 100, nullable = false)
    private String institute;

    @Column(name = "meal_type", length = 50)
    private String mealType;

    @Column(name = "request_state", length = 50)
    private String requestState;

    @OneToMany(mappedBy = "mealRequest", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MealRequestInclude> mealRequestIncludes = new ArrayList<>();

    public MealRequest() {
    }

    public String getInstitute() {
        return institute;
    }

    public void setInstitute(String institute) {
        this.institute = institute;
    }

    public String getMealType() {
        return mealType;
    }

    public void setMealType(String mealType) {
        this.mealType = mealType;
    }

    public String getRequestState() {
        return requestState;
    }

    public void setRequestState(String requestState) {
        this.requestState = requestState;
    }

    public List<MealRequestInclude> getMealRequestIncludes() {
        return mealRequestIncludes;
    }

    public void setMealRequestIncludes(List<MealRequestInclude> mealRequestIncludes) {
        this.mealRequestIncludes = mealRequestIncludes;
    }
}