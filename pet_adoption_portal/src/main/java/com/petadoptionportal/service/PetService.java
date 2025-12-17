package com.petadoptionportal.service;

import com.petadoptionportal.model.Pet;
import com.petadoptionportal.repository.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PetService {
    @Autowired
    private PetRepository petRepository;

    public List<Pet> getAllPets() {
        return petRepository.findAll();
    }

    public List<Pet> getAvailablePets() {
        return petRepository.findByIsAdoptedFalse();
    }

    public Pet addPet(Pet pet) {
        return petRepository.save(pet);
    }

    public Optional<Pet> getPetById(Long id) {
        return petRepository.findById(id);
    }

    public void markAsAdopted(Pet pet) {
        pet.setAdopted(true);
        petRepository.save(pet);
    }
}