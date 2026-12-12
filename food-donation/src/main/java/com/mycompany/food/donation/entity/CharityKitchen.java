package com.mycompany.food.donation.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "charity_kitchen")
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
}