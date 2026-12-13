package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "beneficiary")
public class Beneficiary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "beneficiary_id")
    private Integer id;

    @Column(name = "beneficiary_type", nullable = false, length = 30)
    private String beneficiaryType;   // Individual / Family / Organization

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column(nullable = false, length = 50)
    private String governorate;

    @Column(nullable = false, length = 50)
    private String city;

    @Column(length = 100)
    private String street;

    @OneToMany(mappedBy = "beneficiary", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BeneficiaryPhone> phones = new ArrayList<>();

    @OneToMany(mappedBy = "beneficiary", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BeneficiaryMedicalCondition> medicalConditions = new ArrayList<>();

    @OneToMany(mappedBy = "beneficiary", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MealRequest> mealRequests = new ArrayList<>();

    public Beneficiary() {}

    public Beneficiary(String type, String firstName, String lastName, LocalDate birthDate,
                       String governorate, String city, String street) {
        this.beneficiaryType = type; this.firstName = firstName; this.lastName = lastName;
        this.birthDate = birthDate; this.governorate = governorate;
        this.city = city; this.street = street;
    }

    @Transient
    public Integer getAge() {
        return birthDate == null ? null : Period.between(birthDate, LocalDate.now()).getYears();
    }

    public void addPhone(String phone) {
        BeneficiaryPhone p = new BeneficiaryPhone(phone);
        p.setBeneficiary(this);
        phones.add(p);
    }

    public void addMedicalCondition(String name, String severity, String notes) {
        BeneficiaryMedicalCondition m = new BeneficiaryMedicalCondition(name, severity, notes);
        m.setBeneficiary(this);
        medicalConditions.add(m);
    }

    // Getters & Setters
    public Integer getId() { return id; }
    public String getBeneficiaryType() { return beneficiaryType; }
    public void setBeneficiaryType(String t) { this.beneficiaryType = t; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String f) { this.firstName = f; }
    public String getLastName() { return lastName; }
    public void setLastName(String l) { this.lastName = l; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate d) { this.birthDate = d; }
    public String getGovernorate() { return governorate; }
    public void setGovernorate(String g) { this.governorate = g; }
    public String getCity() { return city; }
    public void setCity(String c) { this.city = c; }
    public String getStreet() { return street; }
    public void setStreet(String s) { this.street = s; }
    public List<BeneficiaryPhone> getPhones() { return phones; }
    public List<BeneficiaryMedicalCondition> getMedicalConditions() { return medicalConditions; }
    public List<MealRequest> getMealRequests() { return mealRequests; }
}