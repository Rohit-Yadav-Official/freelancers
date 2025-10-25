package com.jobapplication.freelancers;


import jakarta.persistence.*;

@Entity
@Table(name="FreeLancer")
public class Freelancer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String name;

    String location;

    @Column(unique = true, nullable = false)
    String username;

    String Expertise;
    String description;
    String image;
    Long money;
    String PunchHiter;
    public Freelancer() {

    }
    public Long getId() {
        return id;

    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getExpertise() {
        return Expertise;
    }

    public void setExpertise(String expertise) {
        Expertise = expertise;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Long getMoney() {
        return money;
    }

    public void setMoney(Long money) {
        this.money = money;
    }

    public String getPunchHiter() {
        return PunchHiter;
    }

    public void setPunchHiter(String punchHiter) {
        PunchHiter = punchHiter;
    }
}

