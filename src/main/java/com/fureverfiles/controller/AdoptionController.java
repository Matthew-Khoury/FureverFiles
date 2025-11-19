package com.fureverfiles.controller;

import com.fureverfiles.model.Adoption;
import com.fureverfiles.service.AdopterService;
import com.fureverfiles.service.AdoptionService;
import com.fureverfiles.service.AnimalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@Controller
@RequestMapping("/api/adoption")
@RequiredArgsConstructor
public class AdoptionController {

    private final AdoptionService adoptionService;
    private final AnimalService animalService;
    private final AdopterService adopterService;

    @GetMapping
    public String showAdoptionManagement(Model model) throws SQLException {
        model.addAttribute("adoptions", adoptionService.getAllAdoptions());
        model.addAttribute("adoption", new Adoption());
        model.addAttribute("animals", animalService.getAllAnimals());
        model.addAttribute("adopters", adopterService.getAllAdopters());
        return "adoptionManagement"; // Thymeleaf template
    }

    @PostMapping("/create")
    public String createAdoption(@ModelAttribute Adoption adoption) throws SQLException {
        adoptionService.createAdoption(adoption);
        return "redirect:/api/adoption";
    }

    @PostMapping("/update")
    public String updateAdoption(@ModelAttribute Adoption adoption) throws SQLException {
        adoptionService.updateAdoption(adoption);
        return "redirect:/api/adoption";
    }

    @PostMapping("/delete")
    public String deleteAdoption(@RequestParam Long id) throws SQLException {
        adoptionService.deleteAdoption(id);
        return "redirect:/api/adoption";
    }

    @ResponseBody
    @GetMapping("/all")
    public List<Adoption> getAllAdoptions() throws SQLException {
        return adoptionService.getAllAdoptions();
    }
}

