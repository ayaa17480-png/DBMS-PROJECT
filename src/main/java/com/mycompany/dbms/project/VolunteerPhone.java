package com.mycompany.dbms.project;

import jakarta.persistence.*;

@Entity
@Table(name = "Volunteer_Phone")
@IdClass(VolunteerPhoneId.class)

public class VolunteerPhone {
    @Id
    @ManyToOne
    @JoinColumn(name = "Volunteer_ID", nullable = false)
    private Volunteer volunteer;

    @Id
    @Column(name = "Phone_Number", nullable = false, length = 20)
    private String phoneNumber;
    
    public VolunteerPhone(){}

    public VolunteerPhone(Volunteer volunteer, String phoneNumber){
        this.volunteer = volunteer;
        this.phoneNumber = phoneNumber;
    }

    public Volunteer getVolunteer(){ return volunteer; }
    public void setVolunteer(Volunteer volunteer) { this.volunteer = volunteer; }

    public String getPhoneNumber(){ return phoneNumber; }
    public void setPhoneNumber(String phoneNumber){ this.phoneNumber = phoneNumber; }

}
