package com.fureverfiles.controller;

import com.fureverfiles.model.Adoption;
import com.fureverfiles.service.AdoptionService;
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

    @GetMapping
    public String showAdoptionManagement(Model model) throws SQLException {
        model.addAttribute("adoptions", adoptionService.getAllAdoptions());
        model.addAttribute("adoption", new Adoption());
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

    /*@ResponseBody
    @GetMapping()
    public Adoption getAdoption(@RequestParam Long id) throws SQLException {
        return adoptionService.getAdoption(id);
    } TODO: Figure this out*/

    @ResponseBody
    @GetMapping("/all")
    public List<Adoption> getAllAdoptions() throws SQLException {
        return adoptionService.getAllAdoptions();
    }
}

