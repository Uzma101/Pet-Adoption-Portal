package com.petadoptionportal.service;

import com.petadoptionportal.model.AdoptionApplication;
import com.petadoptionportal.model.User;
import com.petadoptionportal.repository.AdoptionApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdoptionApplicationService {
    @Autowired
    private AdoptionApplicationRepository applicationRepository;

    public AdoptionApplication submitApplication(AdoptionApplication application) {
        return applicationRepository.save(application);
    }

    public List<AdoptionApplication> getApplicationsByUser(User user) {
        return applicationRepository.findByUser(user);
    }

    public List<AdoptionApplication> getAllApplications() {
        return applicationRepository.findAll();
    }

    public void updateStatus(AdoptionApplication application, String status) {
        application.setStatus(status);
        applicationRepository.save(application);
    }
}
