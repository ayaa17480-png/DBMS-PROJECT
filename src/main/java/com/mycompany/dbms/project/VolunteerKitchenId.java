package com.mycompany.dbms.project;

import java.io.Serializable;
import java.util.Objects;
public class VolunteerKitchenId implements Serializable {
    
    private Long volunteer;
    private Integer kitchen;   

    public VolunteerKitchenId(){}
    public VolunteerKitchenId(Long volunteer, Integer kitchen){
        this.volunteer = volunteer;
        this.kitchen = kitchen;
    }
    
     @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VolunteerKitchenId that = (VolunteerKitchenId) o;
        return Objects.equals(volunteer, that.volunteer) && Objects.equals(kitchen, that.kitchen);
    }
    @Override
    public int hashCode(){
        return Objects.hash(volunteer, kitchen);
    }

    // Getters & Setters
    public Long getVolunteer(){ return volunteer; }
    public void setVolunteer(Long volunteer){ this.volunteer = volunteer; }

    public Integer getKitchen(){ return kitchen; }
    public void setKitchen(Integer kitchen){ this.kitchen = kitchen; }
}