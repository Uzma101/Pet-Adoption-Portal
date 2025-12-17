package com.petadoptionportal.repository;

import com.petadoptionportal.model.AdoptionApplication;
import com.petadoptionportal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdoptionApplicationRepository extends JpaRepository<AdoptionApplication, Long> {
    List<AdoptionApplication> findByUser(User user);
}