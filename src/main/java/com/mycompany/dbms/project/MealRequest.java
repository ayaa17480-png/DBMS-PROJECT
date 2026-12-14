package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
// import org.hibernate.annotations.OnDelete;
// import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "meal_request")
public class MealRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "request_id")
    private Integer requestId;

    // @ManyToOne(fetch = FetchType.LAZY, optional = false)
    // @JoinColumn(name = "beneficiary_id", nullable = false)
    // @OnDelete(action = OnDeleteAction.CASCADE)
    // private Beneficiary beneficiary;

    @Column(name = "request_date")
    private LocalDate requestDate;

    @Column(name = "request_state", length = 50)
    private String requestState;

    @OneToMany(mappedBy = "mealRequest", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MealRequestInclude> includes = new ArrayList<>();

    public MealRequest() {}

    public MealRequest(LocalDate requestDate, String requestState) {
        this.requestDate = requestDate;
        this.requestState = requestState;
    }

    // public MealRequest(Beneficiary beneficiary, LocalDate requestDate, String requestState) {
    //     this.beneficiary = beneficiary;
    //     this.requestDate = requestDate;
    //     this.requestState = requestState;
    // }

    public void addMeal(Meal meal, int quantity) {
        MealRequestInclude inc = new MealRequestInclude(this, meal, quantity);
        includes.add(inc);
        meal.getIncludes().add(inc);
    }

    public Integer getRequestId() { return requestId; }
    public void setRequestId(Integer requestId) { this.requestId = requestId; }

    // public Beneficiary getBeneficiary() { return beneficiary; }
    // public void setBeneficiary(Beneficiary beneficiary) { this.beneficiary = beneficiary; }

    public LocalDate getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDate requestDate) { this.requestDate = requestDate; }

    public String getRequestState() { return requestState; }
    public void setRequestState(String requestState) { this.requestState = requestState; }

    public List<MealRequestInclude> getIncludes() { return includes; }
    public void setIncludes(List<MealRequestInclude> includes) { this.includes = includes; }
}