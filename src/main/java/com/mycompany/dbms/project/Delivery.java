package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.time.LocalDate;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name="Delivery")
@Check(constraints = "quantity > 0 and status in ('Pending','On the way','Delivered','Failed')")
public class Delivery{
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="delivery_id")
    private Long deliveryid;
    
    @Column(name="district" , length=100)
    private String district;
    
    @Column(name="street" , length=150)
    private String street;
    
    @Column(name="city", length=100)
    private String city;
    
    @Column(name="delivery_date" , nullable=false)
    private LocalDate date;
    
    @Column(name="status" , nullable =false , length=50)
    private String status;
    
    @Column(name="quantity",nullable=false)
    private Integer quantity;
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "distribution_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Distribution distribution;

    public Distribution getDistribution(){
        return distribution;
    }
    public void setDistribution(Distribution distribution){
        this.distribution = distribution;
    }

    public Delivery() {}
    
    public Delivery (String district , String street ,String city , LocalDate date , String status , Integer quantity ){
        
        this.district = district;
        this.street = street;
        this.city = city;
        this.date = date;
        this.status = status;
        this.quantity = quantity;
    }
    
    
    public long getDeliveryId(){
        return deliveryid;
    }
    public void setDeliveryId(Long deliveryid){
        this.deliveryid = deliveryid;
    }
    public String getDistrict(){
        return district;
    }
    public void setDistrict(String district){
        this.district = district;
    }
    public String getStreet(){
        return street;
    }
    public void setStreet(String street){
        this.street = street;
    }
    public String getCity(){
        return city;
    }
    public void setCity(String city){
        this.city = city;
    }
    public LocalDate getDate(){
        return date;
    }
    public void setDate(LocalDate date){
        this.date=date;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }
    public Integer getQuantity(){
        return quantity;
    }
    public void setQuantity(Integer quantity){
        this.quantity=quantity;
    }
    

    
}
