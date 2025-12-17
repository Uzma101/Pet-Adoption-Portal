package com.petadoptionportal.controller;

import com.petadoptionportal.model.AdoptionApplication;
import com.petadoptionportal.model.Pet;
import com.petadoptionportal.model.User;
import com.petadoptionportal.service.AdoptionApplicationService;
import com.petadoptionportal.service.PetService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/application")
public class ApplicationController {

    @Autowired
    private AdoptionApplicationService appService;

    @Autowired
    private PetService petService;

    @PostMapping("/submit/{petId}")
    public String submitApplication(@PathVariable Long petId,
                                    @RequestParam String message,
                                    HttpSession session) {
        User user = (User) session.getAttribute("user");
        Pet pet = petService.getPetById(petId).orElse(null);

        if (user == null || pet == null) return "redirect:/login";

        AdoptionApplication application = new AdoptionApplication();
        application.setPet(pet);
        application.setUser(user);
        application.setMessage(message);

        appService.submitApplication(application);
        return "redirect:/";
    }

    @GetMapping("/my")
    public String myApplications(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        model.addAttribute("applications", appService.getApplicationsByUser(user));
        return "my_applications";
    }
}
