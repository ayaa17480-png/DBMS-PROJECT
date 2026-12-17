package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.time.LocalDate;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "distribution")
@Check(constraints = "distribution_status in ('Scheduled','In Progress','Completed','Cancelled')")
public class Distribution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "distribution_id")
    private Integer distributionId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "request_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private MealRequest request;

    @ManyToOne
    @JoinColumn(name = "kitchen_id")
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private CharityKitchen kitchen;

    @Column(name = "distribution_date", nullable = false)
    private LocalDate distributionDate;

    @Column(name = "distribution_status", nullable = false, length = 30)
    private String distributionStatus = "Scheduled";

    public Distribution() {}

    public Distribution(MealRequest request, CharityKitchen kitchen,
            LocalDate distributionDate, String distributionStatus) {
        this.request = request;
        this.kitchen = kitchen;
        this.distributionDate = distributionDate;
        this.distributionStatus = distributionStatus;
    }

    public Integer getDistributionId() { return distributionId; }
    public MealRequest getRequest() { return request; }
    public CharityKitchen getKitchen() { return kitchen; }
    public LocalDate getDistributionDate() { return distributionDate; }
    public String getDistributionStatus() { return distributionStatus; }
    public void setDistributionStatus(String s) { this.distributionStatus = s; }
}
