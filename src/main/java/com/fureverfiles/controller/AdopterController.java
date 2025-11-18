package com.fureverfiles.controller;

import com.fureverfiles.model.Adopter;
import com.fureverfiles.model.Task;
import com.fureverfiles.service.AdopterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@Controller
@RequestMapping("/api/adopter")
@RequiredArgsConstructor
public class AdopterController {

    private final AdopterService adopterService;

    @GetMapping
    public String showAdopterManagement(Model model) throws SQLException {
        model.addAttribute("adopters", adopterService.getAllAdopters());
        model.addAttribute("adopter", new Task());
        return "adopterManagement"; // Thymeleaf template
    }

    @PostMapping("/create")
    public String createAdopter(@ModelAttribute Adopter adopter) throws SQLException {
        adopterService.createAdopter(adopter);
        return "redirect:/api/adopter";
    }

    @PostMapping("/update")
    public String updateAdopter(@ModelAttribute Adopter adopter) throws SQLException {
        adopterService.updateAdopter(adopter);
        return "redirect:/api/adopter";
    }

    @PostMapping("/delete")
    public String deleteAdopter(@RequestParam Long id) throws SQLException {
        adopterService.deleteAdopter(id);
        return "redirect:/api/adopter";
    }

    /*@ResponseBody
    @GetMapping()
    public Adopter getAdopter(@RequestBody @Valid Adopter adopter) throws SQLException {
        return adopterService.getAdopter(adopter);
    } TODO: Figure this out */

    @ResponseBody
    @GetMapping("/all")
    public List<Adopter> getAllAdopters() throws SQLException {
        return adopterService.getAllAdopters();
    }
}
