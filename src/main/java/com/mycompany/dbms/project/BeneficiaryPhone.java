package com.mycompany.dbms.project;

import jakarta.persistence.*;

@Entity
@Table(name = "beneficiary_phone",
       uniqueConstraints = @UniqueConstraint(columnNames = {"beneficiary_id", "phone"}))
public class BeneficiaryPhone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 20)
    private String phone;

    @ManyToOne(optional = false)
    @JoinColumn(name = "beneficiary_id", nullable = false)
    private Beneficiary beneficiary;

    public BeneficiaryPhone() {}
    public BeneficiaryPhone(String phone) { this.phone = phone; }

    public Integer getId() { return id; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Beneficiary getBeneficiary() { return beneficiary; }
    public void setBeneficiary(Beneficiary b) { this.beneficiary = b; }
}