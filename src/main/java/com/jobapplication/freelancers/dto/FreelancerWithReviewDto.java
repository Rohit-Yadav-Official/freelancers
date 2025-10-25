package com.jobapplication.freelancers.dto;

import com.jobapplication.freelancers.external.Reviews;

import java.util.List;

public class FreelancerWithReviewDto {
   private Long id;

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

    public List<com.jobapplication.freelancers.external.Reviews> getReviews() {
        return Reviews;
    }

    public void setReviews(List<com.jobapplication.freelancers.external.Reviews> reviews) {
        Reviews = reviews;
    }

    private String name;
   private String location;
   private String username;
   private String Expertise;
   private String description;
   private String image;
   private Long money;
   private String PunchHiter;

   private List<Reviews> Reviews;

}
