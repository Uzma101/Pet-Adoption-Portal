package com.petadoptionportal.controller;

import com.petadoptionportal.model.AdoptionApplication;
import com.petadoptionportal.model.Pet;
import com.petadoptionportal.service.AdoptionApplicationService;
import com.petadoptionportal.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private PetService petService;

    @Autowired
    private AdoptionApplicationService appService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("applications", appService.getAllApplications());
        return "admin_dashboard";
    }

    @GetMapping("/add-pet")
    public String addPetForm(Model model) {
        model.addAttribute("pet", new Pet());
        return "add_pet";
    }

    @PostMapping("/add-pet")
    public String addPet(@ModelAttribute Pet pet) {
        petService.addPet(pet);
        return "redirect:/";
    }

    @PostMapping("/update-status/{id}")
    public String updateStatus(@PathVariable Long id, @RequestParam String status) {
        AdoptionApplication app = appService.getAllApplications().stream()
                .filter(a -> a.getId().equals(id)).findFirst().orElse(null);

        if (app != null) {
            appService.updateStatus(app, status);
            if (status.equalsIgnoreCase("APPROVED")) {
                petService.markAsAdopted(app.getPet());
            }
        }
        return "redirect:/admin/dashboard";
    }
}
