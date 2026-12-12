package com.mycompany.food.donation.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "donation_item")
public class DonationItem {

    // The composite primary key (donation_id + item_id)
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

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("donationId")
    @JoinColumn(name = "donation_id")
    private Donation donation;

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