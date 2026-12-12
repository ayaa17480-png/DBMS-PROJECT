package com.mycompany.food.donation.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "donation")
public class Donation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "donation_id")
    private Integer donationId;

    @Column(name = "donation_date", nullable = false)
    private LocalDate donationDate;

    @Column(name = "status", nullable = false, length = 20)
    private String status;

    @Column(name = "notes", length = 255)
    private String notes;

    // Many donations -> one donor (foreign key donor_id)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "donor_id", nullable = false)
    private Donor donor;

    // Many donations -> one kitchen (foreign key kitchen_id)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "kitchen_id", nullable = false)
    private CharityKitchen kitchen;

    public Donation() {
    }

    public Donation(LocalDate donationDate, String status, String notes,
                    Donor donor, CharityKitchen kitchen) {
        this.donationDate = donationDate;
        this.status = status;
        this.notes = notes;
        this.donor = donor;
        this.kitchen = kitchen;
    }

    public Integer getDonationId() { return donationId; }
    public void setDonationId(Integer donationId) { this.donationId = donationId; }

    public LocalDate getDonationDate() { return donationDate; }
    public void setDonationDate(LocalDate donationDate) { this.donationDate = donationDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Donor getDonor() { return donor; }
    public void setDonor(Donor donor) { this.donor = donor; }

    public CharityKitchen getKitchen() { return kitchen; }
    public void setKitchen(CharityKitchen kitchen) { this.kitchen = kitchen; }
}