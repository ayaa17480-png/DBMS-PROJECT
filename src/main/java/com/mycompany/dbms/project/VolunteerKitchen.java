package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "Volunteer_Kitchen")
@IdClass(VolunteerKitchenId.class)

public class VolunteerKitchen {
    
    @Id
    @ManyToOne
    @JoinColumn(name = "Volunteer_ID", nullable = false)
    private Volunteer volunteer;

    @Id
    @ManyToOne
    @JoinColumn(name = "Kitchen_ID", nullable = false)
    private CharityKitchen kitchen; 

    @Column(name = "Join_Date")
    private LocalDate joinDate = LocalDate.now();

    @Column(name = "Hours_Worked")
    private Integer hoursWorked = 0;

    @Column(name = "Role", nullable = false, length = 50)
    private String role;

    public VolunteerKitchen(){}
    public VolunteerKitchen(Volunteer volunteer, CharityKitchen kitchen, LocalDate joinDate, Integer hoursWorked, String role) {
        this.volunteer = volunteer;
        this.kitchen = kitchen;
        this.joinDate = joinDate;
        this.hoursWorked = hoursWorked;
        this.role = role;
    }

    public Volunteer getVolunteer(){ return volunteer; }
    public void setVolunteer(Volunteer volunteer){ this.volunteer = volunteer; }

    public CharityKitchen getKitchen(){ return kitchen; }
    public void setKitchen(CharityKitchen kitchen){ this.kitchen = kitchen; }

    public LocalDate getJoinDate(){ return joinDate; }
    public void setJoinDate(LocalDate joinDate) { this.joinDate = joinDate; }

    public Integer getHoursWorked(){ return hoursWorked; }
    public void setHoursWorked(Integer hoursWorked) { this.hoursWorked = hoursWorked; }

    public String getRole(){ return role; }
    public void setRole(String role){ this.role = role; }
}
