package com.mycompany.dbms.project;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "Volunteer")
public class Volunteer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Volunteer_ID")
    private Long volunteerId;
    @Column(name = "First_Name", nullable = false, length = 50)
    private String firstName;
    @Column(name = "Last_Name", nullable = false, length = 50)
    private String lastName;
    @Column(name = "Email", nullable = false, unique = true, length = 100)
    private String email;
    @Column(name = "Birth_Date", nullable = false)
    private LocalDate birthDate;
    @Column(name = "Status", length = 20)
    private String status = "Active";
    @Column(name = "location", length = 100)
    private String location;

    public Volunteer(){}
    
    public Volunteer(String firstName, String lastName, String email, LocalDate birthDate, String status){
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.birthDate = birthDate;
        this.status = status;
    }
    
    public Long getVolunteerId(){ return volunteerId; }
    public void setVolunteerId(Long volunteerId){ this.volunteerId = volunteerId; }

    public String getFirstName(){ return firstName; }
    public void setFirstName(String firstName){ this.firstName = firstName; }

    public String getLastName(){ return lastName; }
    public void setLastName(String lastName){ this.lastName = lastName; }

    public String getEmail(){ return email; }
    public void setEmail(String email){ this.email = email; }

    public LocalDate getBirthDate(){ return birthDate; }
    public void setBirthDate(LocalDate birthDate){ this.birthDate = birthDate; }

    public String getStatus(){ return status; }
    public void setStatus(String status){ this.status = status; }

    public String getLocation(){ return location; }
    public void setLocation(String location){ this.location = location; }
    
}      