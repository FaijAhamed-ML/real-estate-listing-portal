package org.uberapp.slitprojectspring.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table( name = "properties")

public class Property {


    @Id
    @GeneratedValue( strategy =  GenerationType.IDENTITY)
    private Long id ;

    private double  value ;

    private String details ;

    private String description ;

    private LocalDateTime   createdAt  ;
    private LocalDateTime updateAt ;

    private String location ;
    private String  contactNumber ;

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getContactNumber() {
        return contactNumber;
    }




    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    @Column( name = "image_path")
    private String imagePath;

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    @ManyToOne
    @JoinColumn( name = "user_id")
    private User user ;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(LocalDateTime updateAt) {
        this.updateAt = updateAt;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
