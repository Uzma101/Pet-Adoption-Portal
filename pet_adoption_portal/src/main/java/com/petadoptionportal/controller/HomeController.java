package com.petadoptionportal.controller;

import com.petadoptionportal.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private PetService petService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("pets", petService.getAvailablePets());
        return "home";
    }
}
