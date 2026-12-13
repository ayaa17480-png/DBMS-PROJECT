package com.mycompany.dbms.project;

import jakarta.persistence.*;

@Entity
@Table(name = "beneficiary_medical_condition",
       uniqueConstraints = @UniqueConstraint(columnNames = {"beneficiary_id", "condition_name"}))
public class BeneficiaryMedicalCondition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "condition_name", nullable = false, length = 100)
    private String conditionName;

    @Column(nullable = false, length = 30)
    private String severity;   // Mild / Moderate / Severe

    @Column(columnDefinition = "TEXT")
    private String notes;

    @ManyToOne(optional = false)
    @JoinColumn(name = "beneficiary_id", nullable = false)
    private Beneficiary beneficiary;

    public BeneficiaryMedicalCondition() {}
    public BeneficiaryMedicalCondition(String name, String severity, String notes) {
        this.conditionName = name; this.severity = severity; this.notes = notes;
    }

    public Integer getId() { return id; }
    public String getConditionName() { return conditionName; }
    public void setConditionName(String n) { this.conditionName = n; }
    public String getSeverity() { return severity; }
    public void setSeverity(String s) { this.severity = s; }
    public String getNotes() { return notes; }
    public void setNotes(String n) { this.notes = n; }
    public Beneficiary getBeneficiary() { return beneficiary; }
    public void setBeneficiary(Beneficiary b) { this.beneficiary = b; }
}