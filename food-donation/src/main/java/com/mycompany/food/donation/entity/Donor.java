package com.mycompany.food.donation.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "donor")
public class Donor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "donor_id")
    private Integer donorId;

    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Column(name = "donor_type", nullable = false, length = 30)
    private String donorType;

    @Column(name = "email", unique = true, length = 100)
    private String email;

    @Column(name = "registration_date", nullable = false)
    private LocalDate registrationDate;

    // A donor can have many phone numbers -> separate table "donor_phone"
    @ElementCollection
    @CollectionTable(name = "donor_phone", joinColumns = @JoinColumn(name = "donor_id"))
    @Column(name = "phone", length = 20)
    private Set<String> phones = new HashSet<>();

    // Hibernate needs an empty constructor
    public Donor() {
    }

    public Donor(String firstName, String lastName, String donorType,
                 String email, LocalDate registrationDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.donorType = donorType;
        this.email = email;
        this.registrationDate = registrationDate;
    }

    public Integer getDonorId() { return donorId; }
    public void setDonorId(Integer donorId) { this.donorId = donorId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getDonorType() { return donorType; }
    public void setDonorType(String donorType) { this.donorType = donorType; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }

    public Set<String> getPhones() { return phones; }
    public void setPhones(Set<String> phones) { this.phones = phones; }
}