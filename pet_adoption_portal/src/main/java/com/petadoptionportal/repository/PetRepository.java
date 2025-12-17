package com.petadoptionportal.repository;
import com.petadoptionportal.model.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PetRepository extends JpaRepository<Pet, Long> {
    List<Pet> findByIsAdoptedFalse(); // List available pets
}