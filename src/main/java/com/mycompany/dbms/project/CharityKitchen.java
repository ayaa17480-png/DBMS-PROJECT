package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.Period;
import java.util.HashSet;
import java.util.Set;
import org.hibernate.annotations.Check;

@Entity
@Table(name = "charity_kitchen")
@Check(constraints = "capacity > 0")
public class CharityKitchen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "kitchen_id")
    private Integer kitchenId;

    @Column(name = "kitchen_name", nullable = false, length = 100)
    private String kitchenName;

    @Column(name = "street", length = 100)
    private String street;

    @Column(name = "city", length = 50)
    private String city;

    @Column(name = "capacity")
    private Integer capacity;

    @Column(name = "governorate", length = 50)
    private String governorate;

    @Column(name = "opening_date")
    private LocalDate openingDate;

    // Multivalued attribute -> separate table "kitchen_phone"
    @ElementCollection
    @CollectionTable(name = "kitchen_phone", joinColumns = @JoinColumn(name = "kitchen_id"))
    @Column(name = "phone", length = 20)
    private Set<String> phones = new HashSet<>();

    public CharityKitchen() {
    }

    public CharityKitchen(String kitchenName, String street, String city, Integer capacity) {
        this.kitchenName = kitchenName;
        this.street = street;
        this.city = city;
        this.capacity = capacity;
    }

    public Integer getKitchenId() { return kitchenId; }
    public void setKitchenId(Integer kitchenId) { this.kitchenId = kitchenId; }

    public String getKitchenName() { return kitchenName; }
    public void setKitchenName(String kitchenName) { this.kitchenName = kitchenName; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }

    public String getGovernorate() { return governorate; }
    public void setGovernorate(String governorate) { this.governorate = governorate; }

    public LocalDate getOpeningDate() { return openingDate; }
    public void setOpeningDate(LocalDate openingDate) { this.openingDate = openingDate; }

    public Set<String> getPhones() { return phones; }

    // Derived attribute: calculated, never stored
    @Transient
    public Integer getYearsActive() {
        return openingDate == null ? null : Period.between(openingDate, LocalDate.now()).getYears();
    }
}
