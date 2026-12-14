package com.mycompany.dbms.project;

import java.io.Serializable;
import java.util.Objects;

public class VolunteerPhoneId implements Serializable{
    private Long volunteer;
    private String phoneNumber;
    
    public VolunteerPhoneId(){}
    public VolunteerPhoneId(Long volunteer, String phoneNumber){
        this.volunteer = volunteer;
        this.phoneNumber = phoneNumber;
    }
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VolunteerPhoneId that = (VolunteerPhoneId) o;
        return Objects.equals(volunteer, that.volunteer) && Objects.equals(phoneNumber, that.phoneNumber);
    }
    @Override
    public int hashCode(){
        return Objects.hash(volunteer, phoneNumber);
    }

    public Long getVolunteer(){ return volunteer; }
    public void setVolunteer(Long volunteer){ this.volunteer = volunteer; }

    public String getPhoneNumber(){ return phoneNumber; }
    public void setPhoneNumber(String phoneNumber){ this.phoneNumber = phoneNumber; }
}
