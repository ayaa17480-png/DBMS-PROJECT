package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "contains")
@org.hibernate.annotations.Check(constraints = "quantity > 0")
public class DonationItem {

    
    @Embeddable
    public static class Id implements Serializable {

        @Column(name = "donation_id")
        private Integer donationId;

        @Column(name = "item_id")
        private Integer itemId;

        public Id() {
        }

        public Id(Integer donationId, Integer itemId) {
            this.donationId = donationId;
            this.itemId = itemId;
        }

        public Integer getDonationId() { return donationId; }
        public Integer getItemId() { return itemId; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Id)) return false;
            Id other = (Id) o;
            return Objects.equals(donationId, other.donationId)
                    && Objects.equals(itemId, other.itemId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(donationId, itemId);
        }
    }

    @EmbeddedId
    private Id id = new Id();
    
     @org.hibernate.annotations.OnDelete(action = org.hibernate.annotations.OnDeleteAction.CASCADE)
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("donationId")
    @JoinColumn(name = "donation_id")
    private Donation donation;
    @org.hibernate.annotations.OnDelete(action = org.hibernate.annotations.OnDeleteAction.CASCADE)
    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("itemId")
    @JoinColumn(name = "item_id")
    private FoodItem foodItem;

    @Column(name = "quantity", nullable = false, precision = 10, scale = 2)
    private BigDecimal quantity;

    public DonationItem() {
    }

    public DonationItem(Donation donation, FoodItem foodItem, BigDecimal quantity) {
        this.donation = donation;
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.id = new Id(donation.getDonationId(), foodItem.getItemId());
    }

    public Id getId() { return id; }
    public void setId(Id id) { this.id = id; }

    public Donation getDonation() { return donation; }
    public void setDonation(Donation donation) { this.donation = donation; }

    public FoodItem getFoodItem() { return foodItem; }
    public void setFoodItem(FoodItem foodItem) { this.foodItem = foodItem; }

    public BigDecimal getQuantity() { return quantity; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }
}