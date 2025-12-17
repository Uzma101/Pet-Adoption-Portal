package com.petadoptionportal.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class AdoptionApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String status = "PENDING"; // PENDING, APPROVED, REJECTED

    private LocalDate applicationDate = LocalDate.now();

    // Relationships
    @ManyToOne
    @JoinColumn(name = "pet_id")
    private Pet pet;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String message; // Optional message from user

    public AdoptionApplication() {
    }

    public AdoptionApplication(String status, LocalDate applicationDate, Pet pet, User user, String message) {
        this.status = status;
        this.applicationDate = applicationDate;
        this.pet = pet;
        this.user = user;
        this.message = message;
    }

    public AdoptionApplication(Long id, String status, LocalDate applicationDate, Pet pet, User user, String message) {
        this.id = id;
        this.status = status;
        this.applicationDate = applicationDate;
        this.pet = pet;
        this.user = user;
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(LocalDate applicationDate) {
        this.applicationDate = applicationDate;
    }

    public Pet getPet() {
        return pet;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
